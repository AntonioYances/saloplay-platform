package com.saloplay.auth.domain.port.in;

import com.saloplay.auth.application.dto.RegisterUserCommand;
import com.saloplay.auth.domain.model.AuthUser;

public interface RegisterUserUseCase {

    AuthUser register(RegisterUserCommand command);

}
