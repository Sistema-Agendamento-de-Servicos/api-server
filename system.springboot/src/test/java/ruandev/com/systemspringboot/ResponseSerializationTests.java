package ruandev.com.systemspringboot;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import ruandev.com.systemspringboot.domain.User;
import ruandev.com.systemspringboot.dto.user.UserResponseDto;
import static org.assertj.core.api.Assertions.assertThat;

class ResponseSerializationTests {
    @Test void userResponseExcludesCredentialsAndRelationships() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("Client");
        user.setPassword("sensitive-hash");
        var json = new ObjectMapper().valueToTree(UserResponseDto.from(user));
        assertThat(json.has("password")).isFalse();
        assertThat(json.has("roles")).isFalse();
        assertThat(json.has("schedulingList")).isFalse();
        assertThat(json.get("name").asText()).isEqualTo("Client");
    }
}
