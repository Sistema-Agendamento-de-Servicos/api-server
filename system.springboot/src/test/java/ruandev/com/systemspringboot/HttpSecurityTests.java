package ruandev.com.systemspringboot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class HttpSecurityTests {
    @Autowired MockMvc mvc;

    @Test void missingTokenReturns401() throws Exception {
        mvc.perform(get("/vehicles/1")).andExpect(status().isUnauthorized());
    }
    @Test void malformedTokenReturns401() throws Exception {
        mvc.perform(get("/vehicles/1").header("Authorization", "Bearer invalid"))
            .andExpect(status().isUnauthorized());
    }
    @Test void wrongSchemeReturns401() throws Exception {
        mvc.perform(get("/vehicles/1").header("Authorization", "Basic invalid"))
            .andExpect(status().isUnauthorized());
    }
    @Test void publicRegistrationStillValidatesBody() throws Exception {
        mvc.perform(post("/auth/register").contentType("application/json").content("{}"))
            .andExpect(status().isBadRequest());
    }

    @Autowired ruandev.com.systemspringboot.service.JwtTokenService tokens;
    @Autowired ruandev.com.systemspringboot.repository.UserRepository users;
    @org.springframework.beans.factory.annotation.Value("${security.jwt.secret}") String secret;

    @Test void expiredTokenReturns401() throws Exception {
        String token = com.auth0.jwt.JWT.create().withIssuer("autocar-api").withSubject("missing@example.test")
            .withExpiresAt(java.time.Instant.now().minusSeconds(60))
            .sign(com.auth0.jwt.algorithms.Algorithm.HMAC256(secret));
        mvc.perform(get("/services").header("Authorization", "Bearer " + token))
            .andExpect(status().isUnauthorized());
    }
    @Test void unknownSubjectReturns401() throws Exception {
        var user = new ruandev.com.systemspringboot.domain.User();
        user.setEmail("missing@example.test");
        String token = tokens.generateToken(new ruandev.com.systemspringboot.util.UserDetailsImpl(user));
        mvc.perform(get("/services").header("Authorization", "Bearer " + token))
            .andExpect(status().isUnauthorized());
    }
    @Test
    @org.springframework.transaction.annotation.Transactional
    void validTokenAuthenticatesExistingUser() throws Exception {
        var user = new ruandev.com.systemspringboot.domain.User();
        user.setEmail("fixture@example.test");
        user.setName("Fixture");
        user.setPhone("fixture-phone");
        user.setPassword("fixture-hash");
        user.setRoles(java.util.List.of(ruandev.com.systemspringboot.domain.Role.builder()
            .role(ruandev.com.systemspringboot.util.RoleName.ROLE_USER).build()));
        users.saveAndFlush(user);
        String token = tokens.generateToken(new ruandev.com.systemspringboot.util.UserDetailsImpl(user));
        mvc.perform(get("/services").header("Authorization", "Bearer " + token))
            .andExpect(status().isOk());
    }
}
