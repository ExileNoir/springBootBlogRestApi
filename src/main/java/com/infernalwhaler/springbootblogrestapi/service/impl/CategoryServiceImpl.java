package com.infernalwhaler.springbootblogrestapi.service.impl;

import com.infernalwhaler.springbootblogrestapi.exceptions.ResourceNotFoundException;
import com.infernalwhaler.springbootblogrestapi.mapper.Mapper;
import com.infernalwhaler.springbootblogrestapi.model.Category;
import com.infernalwhaler.springbootblogrestapi.payload.CategoryDto;
import com.infernalwhaler.springbootblogrestapi.repository.ICategoryRepository;
import com.infernalwhaler.springbootblogrestapi.service.ICategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Sdeseure
 * @project springboot-blog-rest-api
 * @date 29/08/2025
 */

@Service
public class CategoryServiceImpl implements ICategoryService {

    private final ICategoryRepository categoryRepository;
    private final Mapper mapper;

    public CategoryServiceImpl(ICategoryRepository categoryRepository, Mapper mapper) {
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    /**
     * Add a Category
     *
     * @param categoryDto of Dto Pojo
     * @return CategoryDto
     * @see ICategoryRepository#save(Object)
     */
    @Override
    public CategoryDto addCategory(final CategoryDto categoryDto) {
        final Category category = mapper.mapToCategory(categoryDto);
        return mapper.mapToCategoryDto(categoryRepository.save(category));
    }

    /**
     * get a Category by ID
     *
     * @param id of type Long
     * @return CategoryDto
     * @see ICategoryRepository#findById(Object)
     */
    public CategoryDto getCategoryById(final Long id) {
        return categoryRepository.findById(id)
                .map(mapper::mapToCategoryDto)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));
    }

    /**
     * get all Categories
     *
     * @return List<CategoryDto>
     * @see ICategoryRepository#findAll()
     */
    @Override
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(mapper::mapToCategoryDto)
                .toList();
    }

    /**
     * update a Category
     *
     * @param id          of type Long
     * @param categoryDto of Object CategoryDto
     * @return CategoryDto
     */
    @Override
    public CategoryDto updateCategory(final Long id, final CategoryDto categoryDto) {
        final Category categoryToUpdate = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        categoryToUpdate.setName(categoryDto.getName());
        categoryToUpdate.setDescription(categoryDto.getDescription());

        return mapper.mapToCategoryDto(categoryRepository.save(categoryToUpdate));
    }

    /**
     * delete a Category
     *
     * @param id of type Long
     * @see ICategoryRepository#delete(Object)
     */
    @Override
    public void deleteCategory(final Long id) {
        final Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", id));

        categoryRepository.delete(category);
    }
}
