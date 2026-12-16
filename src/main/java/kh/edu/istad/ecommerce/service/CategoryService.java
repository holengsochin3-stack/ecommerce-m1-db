package kh.edu.istad.ecommerce.service;

import kh.edu.istad.ecommerce.dto.CategoryCreateRequest;
import kh.edu.istad.ecommerce.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAll();

    CategoryResponse getById(Integer id);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    void deleteById(Integer id);

}