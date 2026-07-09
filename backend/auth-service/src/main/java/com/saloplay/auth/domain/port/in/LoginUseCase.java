package com.saloplay.auth.domain.port.in;

import com.saloplay.auth.application.dto.LoginCommand;
import com.saloplay.auth.infrastructure.adapter.in.web.LoginResponse;

public interface LoginUseCase {

    LoginResponse login(LoginCommand command);

}
