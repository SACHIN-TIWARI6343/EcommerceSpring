package com.example.Ecommerce.services;

import com.example.Ecommerce.gateway.ICategoryGateway;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FakestoreCategoryService implements ICategoryServices {

    private final ICategoryGateway categoryGateway;

    public FakestoreCategoryService(ICategoryGateway categoryGateway)
    {
        this.categoryGateway = categoryGateway;
    }

    @Override
    public List<String> getAllCatogories() {
        return  categoryGateway.getAllCategories();
    }

}
