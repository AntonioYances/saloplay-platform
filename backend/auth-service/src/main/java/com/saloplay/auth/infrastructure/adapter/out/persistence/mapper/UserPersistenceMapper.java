package com.saloplay.auth.infrastructure.adapter.out.persistence.mapper;

import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.infrastructure.adapter.out.persistence.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    AuthUser toDomain(UserEntity entity);

    UserEntity toEntity(AuthUser user);

}
