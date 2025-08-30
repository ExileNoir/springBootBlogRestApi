package com.infernalwhaler.springbootblogrestapi.controller;

import com.infernalwhaler.springbootblogrestapi.payload.PostDto;
import com.infernalwhaler.springbootblogrestapi.payload.PostResponse;
import com.infernalwhaler.springbootblogrestapi.service.IPostService;
import com.infernalwhaler.springbootblogrestapi.service.impl.PostServiceImpl;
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
 * Post Rest Controller
 *
 * @author sDeseure
 * @project springboot-blog-rest-api
 * @date 5/10/2021
 */

@RestController
@RequestMapping("/api/posts")
@Tag(name = "CRUD REST API for Post Resource")
public class PostController {

    private final IPostService postService;

    public PostController(IPostService postService) {
        this.postService = postService;
    }


    /**
     * Create Blog Post Rest Api
     *
     * @param postDto request body
     * @return ResponseEntity of PostDto
     * @see IPostService#createPost(PostDto)
     * @see PostServiceImpl#createPost(PostDto)
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "Bearer Auth")
    @Operation(summary = "createPost", description = "Save a Post")
    @ApiResponse(responseCode = "201", description = "Http Status 201 CREATED")
    public ResponseEntity<PostDto> createPost(@Valid @RequestBody final PostDto postDto) {
        return new ResponseEntity<>(postService.createPost(postDto), HttpStatus.CREATED);
    }

    /**
     * Find all Blog Posts Rest Api
     *
     * @param pageNo   of Object Integer
     * @param pageSize of Object Integer
     * @param sortBy   of Object String
     * @param sortDir  of Object String
     * @return ResponseEntity of PostResponse
     * @see IPostService#findAllPosts(Integer, Integer, String, String)
     * @see PostServiceImpl#findAllPosts(Integer, Integer, String, String)
     */
    @GetMapping
    @Operation(summary = "findAllPosts", description = "Find all Posts")
    @ApiResponse(responseCode = "302", description = "HTTP Status 302 FOUND")
    public ResponseEntity<PostResponse> findAllPosts(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) final Integer pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) final Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) final String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) final String sortDir) {
        return new ResponseEntity<>(postService.findAllPosts(pageNo, pageSize, sortBy, sortDir), HttpStatus.FOUND);
    }

    /**
     * Find Post by ID Rest Api
     *
     * @param id of Object Long to retrieve Post
     * @return ResponseEntity PostDto
     * @see IPostService#findById(Long)
     * @see PostServiceImpl#findById(Long) (long)
     */

    @GetMapping("/{id}")
    @Operation(summary = "findPostById", description = "Find Post by ID")
    @ApiResponse(responseCode = "302", description = "HTTP Status 302 FOUND")
    public ResponseEntity<PostDto> findPostById(@PathVariable("id") final Long id) {
        return new ResponseEntity<>(postService.findById(id), HttpStatus.FOUND);
    }

    /**
     * Update Post Rest Api
     *
     * @param id      of Object Long to retrieve Post
     * @param postDto of Object PostDto to update Post
     * @return ResponseEntity of updated PostDto
     * @see IPostService#updatePost(Long, PostDto)
     * @see PostServiceImpl#updatePost(Long, PostDto)
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "Bearer Auth")
    @Operation(summary = "updatePost", description = "update Post")
    @ApiResponse(responseCode = "200", description = "HTTP Status 200 OK")
    public ResponseEntity<PostDto> updatePost(@PathVariable("id") final Long id,
                                              @Valid @RequestBody final PostDto postDto) {
        return new ResponseEntity<>(postService.updatePost(id, postDto), HttpStatus.OK);
    }

    /**
     * Delete Post Rest Api
     *
     * @param id of Object Long to retrieve Post
     * @return ResponseEntity of Object String message
     * @see IPostService#deletePostById(Long)
     * @see PostServiceImpl#deletePostById(Long)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "Bearer Auth")
    @Operation(summary = "deletePost", description = "delete a Post")
    @ApiResponse(responseCode = "202", description = "HTTP Status 202 ACCEPTED")
    public ResponseEntity<String> deletePost(@PathVariable("id") final Long id) {
        postService.deletePostById(id);
        return new ResponseEntity<>("Post Deleted Successfully with id: '" + id + "'", HttpStatus.ACCEPTED);
    }

    /**
     * find all PostsDto's by CategoryID
     *
     * @param categoryId of type Long
     * @return ResponseEntity List of PostDto's
     * @see IPostService#findPostsByCategoryId(Long)
     * @see PostServiceImpl#findPostsByCategoryId(Long)
     *
     */
    @GetMapping("/category/{id}")
    @Operation(summary = "findPostByCategoryId", description = "find a Post by Category ID")
    @ApiResponse(responseCode = "200", description = "HTTP Status 200 OK")
    public ResponseEntity<List<PostDto>> findPostsByCategoryId(@PathVariable("id") final Long categoryId) {
        return new ResponseEntity<>(postService.findPostsByCategoryId(categoryId), HttpStatus.OK);
    }
}
