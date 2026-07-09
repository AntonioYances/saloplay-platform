package com.saloplay.auth.infrastructure.adapter.in.web.mapper;

import com.saloplay.auth.domain.model.AuthUser;
import com.saloplay.auth.infrastructure.adapter.in.web.AuthenticatedUserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthWebMapper {

    AuthenticatedUserResponse toAuthenticatedUserResponse(AuthUser user);

}
