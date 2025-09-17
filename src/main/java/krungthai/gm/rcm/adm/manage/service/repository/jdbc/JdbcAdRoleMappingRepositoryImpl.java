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
public class JdbcAdRoleMappingRepositoryImpl implements JdbcAdRoleMappingRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public Long findRoleIdByAdRoleName(String adRoleName) {
        String sql = "SELECT role_id FROM tb_m_adm_ad_role_mapping WHERE ad_role_name = ? AND active_flag = b'1'";
        try {
            return jdbcTemplate.queryForObject(sql, Long.class, adRoleName);
        } catch (EmptyResultDataAccessException e) {
            return null;
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
    }

}
