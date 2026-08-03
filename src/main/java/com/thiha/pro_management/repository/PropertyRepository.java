package com.thiha.pro_management.repository;

import com.thiha.pro_management.entity.PropertyEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PropertyRepository extends CrudRepository<PropertyEntity, Long> {

    //Query("SELECT p FROM PropertyEntity p Where p.userEntity.id = :userId AND p.title = :title")
    //List<PropertyEntity>  findAllByUserEntityId(@Param("userId") Long userId, @Param("title") long title);
    List<PropertyEntity>  findAllByUserEntityId(@Param("userId") Long userId);
}
