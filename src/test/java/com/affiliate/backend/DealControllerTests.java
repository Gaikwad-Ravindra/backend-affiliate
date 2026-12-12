package com.affiliate.backend;

import com.affiliate.backend.model.Category;
import com.affiliate.backend.model.DealCategory;
import com.affiliate.backend.model.Product;
import com.affiliate.backend.repository.CategoryRepository;
import com.affiliate.backend.repository.DealCategoryRepository;
import com.affiliate.backend.repository.ProductRepository;
import com.affiliate.backend.service.JwtService;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DealControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private DealCategoryRepository dealCategoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private ObjectMapper objectMapper;

    private Category electronics;
    private Category home;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        dealCategoryRepository.deleteAll();
        categoryRepository.deleteAll();
        electronics = category("Electronics", "electronics");
        home = category("Home", "home");
    }

    @Test
    void listsOnlyDealsWithStorefrontProductFields() throws Exception {
        Product deal = product("deal-product", electronics, true);
        product("regular-product", electronics, false);

        MvcResult result = mockMvc.perform(get("/api/deals"))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode products = objectMapper.readTree(result.getResponse().getContentAsString());
        assertEquals(1, products.size());
        JsonNode actual = products.get(0);
        assertEquals(deal.getId(), actual.get("id").asLong());
        assertEquals("deal-product", actual.get("slug").asText());
        assertTrue(actual.get("isDeal").asBoolean());
        assertEquals("electronics", actual.get("category").get("slug").asText());
        assertNotNull(actual.get("name"));
        assertNotNull(actual.get("brand"));
        assertNotNull(actual.get("price"));
        assertNotNull(actual.get("originalPrice"));
        assertNotNull(actual.get("imageUrl"));
        assertNotNull(actual.get("affiliateLink"));
        assertNotNull(actual.get("content"));
    }

    @Test
    void filtersDealsByCategorySlug() throws Exception {
        product("electronics-deal", electronics, true);
        product("home-deal", home, true);

        mockMvc.perform(get("/api/deals").param("category", "electronics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].slug").value("electronics-deal"));
    }

    @Test
    void filtersDealsByDealCategorySlug() throws Exception {
        DealCategory summer = dealCategory("Summer picks", "summer");
        DealCategory winter = dealCategory("Winter picks", "winter");
        Product summerDeal = product("summer-deal", electronics, true);
        summerDeal.setDealCategory(summer);
        productRepository.save(summerDeal);
        Product winterDeal = product("winter-deal", home, true);
        winterDeal.setDealCategory(winter);
        productRepository.save(winterDeal);

        mockMvc.perform(get("/api/deals").param("dealCategory", "summer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].slug").value("summer-deal"));
    }

    @Test
    void findsDealBySlugAndReturnsStandardNotFoundForNonDeals() throws Exception {
        product("available-deal", electronics, true);
        product("not-a-deal", electronics, false);

        mockMvc.perform(get("/api/deals/slug/available-deal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.slug").value("available-deal"));

        mockMvc.perform(get("/api/deals/slug/not-a-deal"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Deal not found"));
    }

    @Test
    void listsDealCategoriesWithoutAdminToken() throws Exception {
        mockMvc.perform(get("/api/deal-categories"))
                .andExpect(status().isOk());
    }

    @Test
    void productWritesRequireJwtAndCreateAndUpdateDealFlag() throws Exception {
        DealCategory dealCategory = dealCategory("Summer picks", "summer");
        String request = """
                {
                  "categoryId": %d,
                  "name": "Admin product",
                  "slug": "admin-product",
                  "brand": "Brand",
                  "price": 25.00,
                  "originalPrice": 30.00,
                  "imageUrl": "https://example.test/image.jpg",
                  "affiliateLink": "https://example.test/buy",
                  "content": "Product details",
                  "isDeal": true,
                  "dealCategoryId": %d
                }
                """.formatted(electronics.getId(), dealCategory.getId());

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isUnauthorized());

        String token = jwtService.generateToken("admin");
        MvcResult created = mockMvc.perform(post("/api/products")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isDeal").value(true))
                .andExpect(jsonPath("$.dealCategory.slug").value("summer"))
                .andReturn();

        long productId = objectMapper.readTree(created.getResponse().getContentAsString())
                .get("id").asLong();
        String updateRequest = request.replace("\"isDeal\": true", "\"isDeal\": false");

        mockMvc.perform(put("/api/products/{id}", productId)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateRequest))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isDeal").value(false));
    }

    @Test
    void dealFlagDefaultsToFalseWhenCreateRequestOmitsIt() throws Exception {
        String request = """
                {
                  "categoryId": %d,
                  "name": "Default product",
                  "slug": "default-product",
                  "price": 25.00,
                  "imageUrl": "https://example.test/image.jpg",
                  "affiliateLink": "https://example.test/buy"
                }
                """.formatted(electronics.getId());

        mockMvc.perform(post("/api/products")
                        .header("Authorization", "Bearer " + jwtService.generateToken("admin"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.isDeal").value(false));
    }

    private Category category(String name, String slug) {
        Category category = new Category();
        category.setName(name);
        category.setSlug(slug);
        return categoryRepository.save(category);
    }

    private DealCategory dealCategory(String name, String slug) {
        DealCategory category = new DealCategory();
        category.setName(name);
        category.setSlug(slug);
        return dealCategoryRepository.save(category);
    }

    private Product product(String slug, Category category, boolean deal) {
        Product product = new Product();
        product.setCategory(category);
        product.setName(slug);
        product.setSlug(slug);
        product.setBrand("Brand");
        product.setPrice(new BigDecimal("25.00"));
        product.setOriginalPrice(new BigDecimal("30.00"));
        product.setImageUrl("https://example.test/image.jpg");
        product.setAffiliateLink("https://example.test/buy");
        product.setContent("Product details");
        product.setDeal(deal);
        return productRepository.save(product);
    }
}
