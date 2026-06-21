package com.aureon.infrastructure.security;

import com.aureon.domain.model.User;
import com.aureon.domain.port.out.UserRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

/**
 * Loads the Google user profile during OAuth2 login and upserts a corresponding
 * {@link User} record keyed by the Google subject identifier.
 */
@Service
public class OAuth2UserServiceImpl extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    public OAuth2UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String googleSub = oAuth2User.getAttribute("sub");
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        String picture = oAuth2User.getAttribute("picture");

        if (googleSub == null || email == null) {
            throw new OAuth2AuthenticationException("Google profile missing required attributes");
        }

        userRepository.upsert(new User(
                null,
                googleSub,
                email,
                name != null ? name : email,
                picture,
                null
        ));

        return oAuth2User;
    }
}
