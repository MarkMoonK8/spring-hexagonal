package com.example.spring.hexagonal.adapter.in.web.interceptor;

import com.example.spring.hexagonal.application.annotation.RequireAuth;
import com.example.spring.hexagonal.application.constant.ServiceErrorCode;
import com.example.spring.hexagonal.application.exception.ServiceException;
import com.example.spring.hexagonal.application.port.in.ValidateTokenUseCase;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    private static final String COOKIE_NAME = "AUTH_TOKEN";

    private final ValidateTokenUseCase validateTokenUseCase;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod method)) {
            return true;
        }
        boolean needAuth = method.hasMethodAnnotation(RequireAuth.class)
                || method.getBeanType().isAnnotationPresent(RequireAuth.class);
        if (!needAuth) {
            return true;
        }

        String token = extractBearer(request);
        if (token == null) token = extractCookie(request);
        if (token == null) {
            throw new ServiceException(ServiceErrorCode.AUTH_TOKEN_MISSING);
        }

        Optional<Claims> claims = validateTokenUseCase.validate(token);
        if (claims.isEmpty()) {
            throw new ServiceException(ServiceErrorCode.AUTH_TOKEN_INVALID);
        }

        request.setAttribute("auth.subject", claims.get().getSubject());
        return true;
    }

    private String extractBearer(HttpServletRequest request) {
        String auth = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (auth != null && auth.startsWith("Bearer ")) {
            return auth.substring("Bearer ".length());
        }
        return null;
    }

    private String extractCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) return null;
        for (Cookie c : cookies) {
            if (COOKIE_NAME.equals(c.getName())) {
                return c.getValue();
            }
        }
        return null;
    }
}
