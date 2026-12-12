package com.affiliate.backend.config;

import com.affiliate.backend.model.DealCategory;
import com.affiliate.backend.repository.DealCategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DealCategoryInitializer implements CommandLineRunner {

    private final DealCategoryRepository repository;

    public DealCategoryInitializer(DealCategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;

        List<DealCategory> categories = List.of(
                dealCategory("Hot Deals", "hot-deals"),
                dealCategory("New Deals", "new-deals"),
                dealCategory("Deal Alerts", "deal-alerts"),
                dealCategory("Hot Deals Online", "hot-deals-online"),
                dealCategory("Freebies & Contests", "freebies-contests"),
                dealCategory("Handpicked Deals on Telegram", "handpicked-deals-on-telegram")
        );
        repository.saveAll(categories);
    }

    private DealCategory dealCategory(String name, String slug) {
        DealCategory category = new DealCategory();
        category.setName(name);
        category.setSlug(slug);
        return category;
    }
}
