package com.aureon.infrastructure.security;

import com.aureon.domain.port.out.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

/**
 * On successful Google login, mints a JWT for the persisted user and redirects
 * the browser to the SPA with the token carried in the URL fragment.
 */
@Component
public class OAuth2LoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final String frontendRedirectUrl;

    public OAuth2LoginSuccessHandler(
            JwtService jwtService,
            UserRepository userRepository,
            @Value("${aureon.frontend.redirect-url}") String frontendRedirectUrl) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.frontendRedirectUrl = frontendRedirectUrl;
    }

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String googleSub = oAuth2User.getAttribute("sub");

        String redirect = userRepository.findByGoogleSub(googleSub)
                .map(user -> {
                    String token = jwtService.generateToken(user.id(), user.email());
                    return UriComponentsBuilder.fromUriString(frontendRedirectUrl)
                            .fragment("token=" + token)
                            .build()
                            .toUriString();
                })
                .orElse(frontendRedirectUrl + "#error=login_failed");

        getRedirectStrategy().sendRedirect(request, response, redirect);
    }
}
