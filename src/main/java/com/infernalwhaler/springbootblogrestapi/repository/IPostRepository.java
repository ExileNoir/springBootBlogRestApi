package com.infernalwhaler.springbootblogrestapi.repository;

import com.infernalwhaler.springbootblogrestapi.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * IPost Repository
 *
 * @author sDeseure
 * @project springboot-blog-rest-api
 * @date 5/10/2021
 */

public interface IPostRepository extends JpaRepository<Post, Long> {

    Optional<Post> findByTitle(final String postTitle);

    List<Post> findByCategoryId(final Long categoryId);
}
