package ruandev.com.systemspringboot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.jdbc.core.JdbcTemplate;
import ruandev.com.systemspringboot.repository.SchedulingRepository;
import ruandev.com.systemspringboot.util.StatusType;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class SchedulingPersistenceTests {
    @Autowired SchedulingRepository repository;
    @Autowired JdbcTemplate jdbc;

    @Test void updateUsesMappedTableAndEnum() {
        jdbc.update("insert into tb_user (id, name, phone, password) values (9001, 'Test', 'fixture', 'hash')");
        jdbc.update("insert into tb_shedulling (id, status, data, time, id_user) values (9001, 'PENDENTE', CURRENT_DATE, CURRENT_TIME, 9001)");
        assertThat(repository.updateByStatus(StatusType.ACEITO, 9001L)).isEqualTo(1);
        assertThat(jdbc.queryForObject("select status from tb_shedulling where id = 9001", String.class))
            .isEqualTo("ACEITO");
    }
    @Test void missingSchedulingIsReportedByRowCount() {
        assertThat(repository.updateByStatus(StatusType.ACEITO, -1L)).isZero();
    }
}
