package ruandev.com.systemspringboot;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.junit.jupiter.api.Test;
import ruandev.com.systemspringboot.domain.User;
import ruandev.com.systemspringboot.service.JwtTokenService;
import ruandev.com.systemspringboot.util.UserDetailsImpl;
import java.time.Instant;
import static org.assertj.core.api.Assertions.*;

class JwtTokenTests {
    private final String secret = "test-only-secret-not-for-deployment-123456789";
    private final JwtTokenService service = new JwtTokenService(secret);

    @Test void generatedTokenPreservesSubject() {
        User user = new User();
        user.setEmail("client@example.test");
        assertThat(service.getSubjectFromToken(service.generateToken(new UserDetailsImpl(user))))
            .isEqualTo(user.getEmail());
    }
    @Test void expiredTokenIsRejected() {
        String token = JWT.create().withIssuer("autocar-api").withSubject("client@example.test")
            .withExpiresAt(Instant.now().minusSeconds(60)).sign(Algorithm.HMAC256(secret));
        assertThatThrownBy(() -> service.getSubjectFromToken(token)).isInstanceOf(JWTVerificationException.class);
    }
    @Test void shortSecretFailsStartup() {
        assertThatThrownBy(() -> new JwtTokenService("short")).isInstanceOf(IllegalArgumentException.class);
    }
}
