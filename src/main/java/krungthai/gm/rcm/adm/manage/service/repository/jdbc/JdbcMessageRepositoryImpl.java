package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcMessageRepositoryImpl implements JdbcMessageRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public String findMessageDescByCode(String messageCode) {
        String sql = "SELECT message_desc FROM tb_s_message WHERE message_code = ?";

        try {
            log.debug("Query message code {} on database", messageCode);
            return jdbcTemplate.queryForObject(sql, String.class, messageCode);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Message code {} not found in database", messageCode);
            return null;
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
    }

}
