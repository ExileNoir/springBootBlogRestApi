package com.infernalwhaler.springbootblogrestapi.service.impl;

import com.infernalwhaler.springbootblogrestapi.controller.PostController;
import com.infernalwhaler.springbootblogrestapi.exceptions.ResourceNotFoundException;
import com.infernalwhaler.springbootblogrestapi.mapper.Mapper;
import com.infernalwhaler.springbootblogrestapi.model.Category;
import com.infernalwhaler.springbootblogrestapi.model.Post;
import com.infernalwhaler.springbootblogrestapi.payload.PostDto;
import com.infernalwhaler.springbootblogrestapi.payload.PostResponse;
import com.infernalwhaler.springbootblogrestapi.repository.ICategoryRepository;
import com.infernalwhaler.springbootblogrestapi.repository.IPostRepository;
import com.infernalwhaler.springbootblogrestapi.service.IPostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Post Service Implementation
 *
 * @author sDeseure
 * @project springboot-blog-rest-api
 * @date 5/10/2021
 */

@Service
public class PostServiceImpl implements IPostService {

    private final IPostRepository postRepository;
    private final ICategoryRepository categoryRepository;
    private final Mapper mapper;


    public PostServiceImpl(IPostRepository postRepository, ICategoryRepository categoryRepository, Mapper mapper) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    /**
     * Create Blog Post
     *
     * @param postDto of Object PostDto
     * @return PostDto
     * @see IPostService#createPost(PostDto)
     * @see PostController#createPost(PostDto)
     */
    @Override
    public PostDto createPost(final PostDto postDto) {
        if (postRepository.findByTitle(postDto.getTitle()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Post with Title: '" + postDto.getTitle() + "' Already Exists");
        }

        final Category category = getCategory(postDto.getCategoryId());

        final Post post = mapper.mapToPost(postDto);
        post.setCategory(category);

        final Post newPost = postRepository.save(post);
        return mapper.mapToPostDto(newPost);
    }

    /**
     * Get all Blog Posts
     *
     * @param pageNo   of Object Integer
     * @param pageSize of Object Integer
     * @param sortBy   of Object String
     * @param sortDir  of Object String
     * @return PostResponse Object
     * @see IPostService#findAllPosts(Integer, Integer, String, String)
     * @see PostController#findAllPosts(Integer, Integer, String, String)
     */
    @Override
    public PostResponse findAllPosts(final Integer pageNo, final Integer pageSize, final String sortBy, final String sortDir) {
        final Sort sort = sortDir.equalsIgnoreCase(Sort.DEFAULT_DIRECTION.name()) ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        final Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        final Page<Post> postPages = postRepository.findAll(pageable);
        if (postPages.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No post pages found");
        }

        final List<Post> posts = postPages.getContent();
        if (posts.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No posts found");
        }

        final List<PostDto> postDtos = posts
                .stream()
                .map(mapper::mapToPostDto)
                .collect(Collectors.toList());

        return new PostResponse(postDtos, postPages.getNumber(), postPages.getSize(), postPages.getTotalElements(), postPages.getTotalPages(), postPages.isLast());
    }

    /**
     * Find Post by ID
     *
     * @param id of Object Long
     * @return PostDto
     * @see IPostService#findById(Long)
     * @see PostController#findPostById(Long)
     */
    @Override
    public PostDto findById(final Long id) {
        return postRepository.findById(id)
                .map(mapper::mapToPostDto)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));
    }

    /**
     * Updates a Post
     *
     * @param id      of Object Long
     * @param postDto of Object PostDto
     * @return PostDto
     * @see IPostService#updatePost(Long, PostDto)
     * @see PostController#updatePost(Long, PostDto)
     */
    @Override
    public PostDto updatePost(final Long id, final PostDto postDto) {
        final Post postToUpdate = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));

        final Category category = getCategory(postDto.getCategoryId());

        postToUpdate.setTitle(postDto.getTitle());
        postToUpdate.setDescription(postDto.getDescription());
        postToUpdate.setContent(postDto.getContent());
        ;
        postToUpdate.setCategory(category);

        return mapper.mapToPostDto(postRepository.save(postToUpdate));
    }

    /**
     * Deletes a Post
     *
     * @param id of Object Long
     * @see IPostService#deletePostById(Long)
     * @see PostController#deletePost(Long)
     */
    @Override
    public void deletePostById(final Long id) {
        final Post postToDelete = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "id", id));

        postRepository.delete(postToDelete);
    }

    /**
     * find all PostsDto's by CategoryID
     *
     * @param categoryId of type Long
     * @return List of PostDto's
     * @see IPostService#findPostsByCategoryId(Long)
     *
     */
    @Override
    public List<PostDto> findPostsByCategoryId(final Long categoryId) {
        final Category category = getCategory(categoryId);

        return postRepository.findByCategoryId(category.getId())
                .stream()
                .map(mapper::mapToPostDto)
                .collect(Collectors.toList());
    }

    private Category getCategory(final Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "id", categoryId));
    }
}
