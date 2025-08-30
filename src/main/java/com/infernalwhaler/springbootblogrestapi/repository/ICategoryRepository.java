package com.infernalwhaler.springbootblogrestapi.repository;

import com.infernalwhaler.springbootblogrestapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Sdeseure
 * @project springboot-blog-rest-api
 * @date 29/08/2025
 */

public interface ICategoryRepository extends JpaRepository<Category, Long> {

}
