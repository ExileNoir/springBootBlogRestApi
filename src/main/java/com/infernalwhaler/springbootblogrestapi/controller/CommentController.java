package com.infernalwhaler.springbootblogrestapi.controller;

import com.infernalwhaler.springbootblogrestapi.payload.CommentDto;
import com.infernalwhaler.springbootblogrestapi.service.ICommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Comment Rest Controller
 *
 * @author sDeseure
 * @project springboot-blog-rest-api
 * @date 8/10/2021
 */

@RestController
@RequestMapping("/api/posts/")
@Tag(name = "CRUD REST API for Comment Resource")
public class CommentController {

    private final ICommentService commentService;

    public CommentController(ICommentService commentService) {
        this.commentService = commentService;
    }

    /**
     * Create Comment Rest Api
     *
     * @param postId     of Object Long
     * @param commentDto request body
     * @return ResponseEntity of CommentDto
     * @see ICommentService#createComment(Long, CommentDto)
     */
    @PostMapping("{postId}/comments")
    @Operation(summary = "createComment", description = "save a Comment")
    @ApiResponse(responseCode = "202", description = "HTTP Status 202 CREATED")
    public ResponseEntity<CommentDto> createComment(@PathVariable("postId") final Long postId,
                                                    @Valid @RequestBody final CommentDto commentDto) {
        return new ResponseEntity<>(commentService.createComment(postId, commentDto), HttpStatus.CREATED);
    }

    /**
     * Find all Comments linked to a Post Rest Api
     *
     * @param postId of Object Long, as verification of existing Post
     * @return ResponseEntity of CommentDtos
     * @see ICommentService#findCommentsByPostId(Long)
     */
    @GetMapping("{postId}/comments")
    @Operation(summary = "findCommentsByPostId", description = "Find Comment by Post ID")
    @ApiResponse(responseCode = "302", description = "HTTP Status 302 FOUND")
    public ResponseEntity<List<CommentDto>> findCommentsByPostId(@PathVariable("postId") final Long postId) {
        return new ResponseEntity<>(commentService.findCommentsByPostId(postId), HttpStatus.FOUND);
    }

    /**
     * Find Comment by ID Rest Api
     *
     * @param postId of Object Long, as verification of existing Post
     * @param id     of Object long to retrieve the Comment
     * @return ResponseEntity of CommentDto
     * @see ICommentService#findCommentById(Long, Long)
     */
    @GetMapping("{postId}/comments/{id}")
    @Operation(summary = "findCommentById", description = "Find Comment by ID")
    @ApiResponse(responseCode = "302", description = "HTTP Status 302 FOUND")
    public ResponseEntity<CommentDto> findCommentById(@PathVariable("postId") final Long postId,
                                                      @PathVariable("id") final Long id) {
        return new ResponseEntity<>(commentService.findCommentById(postId, id), HttpStatus.FOUND);
    }

    /**
     * Update Comment Rest Api
     *
     * @param postId     of Object Long, as verification of existing Post
     * @param id         of Object long to retrieve the Comment
     * @param commentDto new content to update
     * @return ResponseEntity of updated CommentDto
     * @see ICommentService#updateComment(Long, Long, CommentDto)
     */
    @PutMapping("{postId}/comments/{id}")
    @Operation(summary = "updateComment", description = "update Comment")
    @ApiResponse(responseCode = "200", description = "HTTP Status 200 OK")
    public ResponseEntity<CommentDto> updateComment(@PathVariable("postId") final Long postId,
                                                    @PathVariable("id") final Long id,
                                                    @Valid @RequestBody final CommentDto commentDto) {
        return new ResponseEntity<>(commentService.updateComment(postId, id, commentDto), HttpStatus.ACCEPTED);
    }

    /**
     * Delete Comment Rest Api
     *
     * @param postId of Object Long, as verification of existing Post
     * @param id     of Object long to retrieve the Comment
     * @return ResponseEntity  of Object String message
     * @see ICommentService#deleteComment(Long, Long)
     */
    @DeleteMapping("{postId}/comments/{id}")
    @Operation(summary = "deleteComment", description = "delete a Comment")
    @ApiResponse(responseCode = "202", description = "HTTP Status 202 ACCEPTED")
    public ResponseEntity<String> deleteComment(@PathVariable("postId") final Long postId,
                                                @PathVariable("id") final Long id) {
        commentService.deleteComment(postId, id);
        return new ResponseEntity<>("Comment deleted successfully", HttpStatus.OK);
    }
}
