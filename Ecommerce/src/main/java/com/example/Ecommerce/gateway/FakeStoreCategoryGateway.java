package com.example.Ecommerce.gateway;

import com.example.Ecommerce.gateway.api.FakeStoreCategoryApi;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FakeStoreCategoryGateway implements ICategoryGateway {

    private final FakeStoreCategoryApi fakeStoreCategoryApi;

    public FakeStoreCategoryGateway(FakeStoreCategoryApi fakeStoreCategoryApi) {
        this.fakeStoreCategoryApi = fakeStoreCategoryApi;
    }


    @Override
    public List<String> getAllCategories() {
        try {
            return fakeStoreCategoryApi.getAllCategories()
                    .execute()
                    .body();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch categories");
        }
    }
}