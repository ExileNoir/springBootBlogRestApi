package com.infernalwhaler.springbootblogrestapi.controller;

import com.infernalwhaler.springbootblogrestapi.payload.CategoryDto;
import com.infernalwhaler.springbootblogrestapi.service.ICategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Sdeseure
 * @project springboot-blog-rest-api
 * @date 29/08/2025
 */

@RestController
@RequestMapping("/api/categories")
@Tag(name = "CRUD REST API for Category Resource")
public class CategoryController {

    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * create a Category
     *
     * @param categoryDto of Dto Pojo
     * @return ResponseEntity of CategoryDto
     * @see ICategoryService#addCategory(CategoryDto)
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "Bearer Auth")
    @Operation(summary = "addCategory", description = "save a Category")
    @ApiResponse(responseCode = "202", description = "HTTP Status 202 CREATED")
    public ResponseEntity<CategoryDto> addCategory(@RequestBody final CategoryDto categoryDto) {
        return new ResponseEntity<>(categoryService.addCategory(categoryDto), HttpStatus.CREATED);
    }

    /**
     * get a Category by ID
     *
     * @param id of type Long
     * @return ResponseEntity of CategoryDto
     * @see ICategoryService#getCategoryById(Long)
     */
    @GetMapping("/{id}")
    @Operation(summary = "findCategoryById", description = "Find Category by ID")
    @ApiResponse(responseCode = "302", description = "HTTP Status 302 FOUND")
    public ResponseEntity<CategoryDto> findCategoryById(@PathVariable final Long id) {
        return new ResponseEntity<>(categoryService.getCategoryById(id), HttpStatus.FOUND);
    }

    /**
     * get all Categories
     *
     * @return ResponseEntity of list CategoryDto's
     * @see ICategoryService#getAllCategories()
     */
    @GetMapping
    @Operation(summary = "getAllCategories", description = "Find All Categories")
    @ApiResponse(responseCode = "302", description = "HTTP Status 302 FOUND")
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.FOUND);
    }

    /**
     * update a Category
     *
     * @param id          of type Long
     * @param categoryDto of Object CategoryDto
     * @return ResponseEntity of type CategoryDto
     * @see ICategoryService#updateCategory(Long, CategoryDto)
     */
    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "Bearer Auth")
    @Operation(summary = "updateCategory", description = "update Category")
    @ApiResponse(responseCode = "200", description = "HTTP Status 200 OK")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable final Long id,
                                                      @Valid @RequestBody final CategoryDto categoryDto) {
        return new ResponseEntity<>(categoryService.updateCategory(id, categoryDto), HttpStatus.OK);
    }

    /**
     * delete a Category
     *
     * @param id of type Long
     * @see ICategoryService#deleteCategory(Long)
     */
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "Bearer Auth")
    @Operation(summary = "deleteCategory", description = "delete a Category")
    @ApiResponse(responseCode = "202", description = "HTTP Status 202 ACCEPTED")
    public ResponseEntity<String> deleteCategory(@PathVariable final Long id) {
        categoryService.deleteCategory(id);
        return new ResponseEntity<>("Category Deleted Successfully with id: '" + id + "'", HttpStatus.ACCEPTED);
    }
}
