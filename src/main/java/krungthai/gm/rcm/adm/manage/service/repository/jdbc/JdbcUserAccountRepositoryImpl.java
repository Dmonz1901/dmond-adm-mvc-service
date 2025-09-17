package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.controller.vm.ConditionUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

import static krungthai.gm.rcm.adm.manage.service.common.JdbcConstants.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcUserAccountRepositoryImpl implements JdbcUserAccountRepository {

    private final JdbcTemplate jdbcTemplate;

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private static UserAccountDTO getUserAccountDTO(UserAccountDTO user, Long generatedId) {
        UserAccountDTO dto = new UserAccountDTO();
        dto.setUserId(generatedId);
        dto.setUsername(user.getUsername());
        dto.setActive(user.isActive());
        dto.setFirstNameEn(user.getFirstNameEn());
        dto.setLastNameEn(user.getLastNameEn());
        dto.setFirstNameTh(user.getFirstNameTh());
        dto.setLastNameTh(user.getLastNameTh());
        dto.setEmail(user.getEmail());
        dto.setDepartmentCode(user.getDepartmentCode());
        dto.setRoleId(user.getRoleId());
        return dto;
    }

    @Override
    public UserAccountDTO saveUserAccount(UserAccountDTO user) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        Long id;
        try {
            String sql = """
                    INSERT INTO tb_m_adm_user_account (
                        id, username, active_flag, first_name_en, last_name_en,
                        first_name_th, last_name_th, email, department_code, role_id
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    ON DUPLICATE KEY UPDATE
                        username = VALUES(username),
                        active_flag = VALUES(active_flag),
                        first_name_en = VALUES(first_name_en),
                        last_name_en = VALUES(last_name_en),
                        first_name_th = VALUES(first_name_th),
                        last_name_th = VALUES(last_name_th),
                        email = VALUES(email),
                        department_code = VALUES(department_code),
                        role_id = VALUES(role_id),
                        updated_by = 'system',
                        updated_date = NOW()
                    """;

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setObject(1, user.getUserId());
                ps.setString(2, user.getUsername());
                ps.setBoolean(3, user.isActive());
                ps.setString(4, user.getFirstNameEn());
                ps.setString(5, user.getLastNameEn());
                ps.setString(6, user.getFirstNameTh());
                ps.setString(7, user.getLastNameTh());
                ps.setString(8, user.getEmail());
                ps.setString(9, user.getDepartmentCode());
                ps.setObject(10, user.getRoleId());
                return ps;
            }, keyHolder);

            id = user.getUserId() != null
                    ? user.getUserId()
                    : (keyHolder.getKey() != null ? keyHolder.getKey().longValue() : null);
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }

        return getUserAccountDTO(user, id);
    }

    @Override
    public UserAccountDTO findByUsername(String username) {
        UserAccountDTO userAccountDTO;
        try {
            String sql = """
                    SELECT
                        u.id AS user_id,
                        u.username,
                        u.active_flag AS active,
                        u.first_name_en,
                        u.last_name_en,
                        u.first_name_th,
                        u.last_name_th,
                        u.email,
                        u.department_code,
                        r.id AS role_id,
                        r.role_code,
                        r.role_name,
                        m.menu_path
                    FROM tb_m_adm_user_account u
                    INNER JOIN tb_m_adm_role r ON u.role_id = r.id
                    INNER JOIN tb_m_adm_menu m on m.id =r.default_menu_id
                    WHERE u.username = ?
                      AND u.active_flag = TRUE
                    """;
            userAccountDTO = jdbcTemplate.queryForObject(sql, new UserAccountDTORowMapper(), username);
        } catch (EmptyResultDataAccessException e) {
            return null;
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }
        return userAccountDTO;
    }

    private static void logError(String message) {
        log.error("JDBC Exception occurred: {}", message);
    }

    private static class UserAccountDTORowMapper implements RowMapper<UserAccountDTO> {
        @Override
        public UserAccountDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            return UserAccountDTO.builder()
                    .userId(rs.getLong("user_id"))
                    .username(rs.getString("username"))
                    .active(rs.getBoolean("active"))
                    .firstNameEn(rs.getString("first_name_en"))
                    .lastNameEn(rs.getString("last_name_en"))
                    .firstNameTh(rs.getString("first_name_th"))
                    .lastNameTh(rs.getString("last_name_th"))
                    .email(rs.getString("email"))
                    .departmentCode(rs.getString("department_code"))
                    .roleId(rs.getLong("role_id"))
                    .roleCode(rs.getString("role_code"))
                    .roleName(rs.getString("role_name"))
                    .defaultMenuPath(rs.getString("menu_path"))
                    .build();
        }
    }


    @Override
    public SearchDTO searchUserAccount(SearchUserAccountVM searchVM) {
        ConditionUserAccountVM condition = searchVM.condition();
        int page = Optional.of(searchVM.pageable().currentPage()).orElse(0);
        int size = Optional.of(searchVM.pageable().rowPerPage()).orElse(0);
        int offset = (page - 1) * size;

        String orderByClause = searchVM.pageable().sort().stream()
                .map(sortDTO -> sortDTO.orderBy() + " " + sortDTO.orderDirection())
                .collect(Collectors.joining(", "));

        if (!orderByClause.isEmpty()) {
            orderByClause = ORDER_BY + orderByClause;
        }

        List<SqlParameter> parameters = Arrays.asList(
                new SqlParameter(Types.VARCHAR),   // username
                new SqlParameter(Types.VARCHAR),  // firstNameEn
                new SqlParameter(Types.VARCHAR),  // lastNameEn
                new SqlParameter(Types.VARCHAR),  // firstNameTh
                new SqlParameter(Types.VARCHAR),  // lastNameTh
                new SqlParameter(Types.VARCHAR),  // roleCode
                new SqlParameter(Types.BOOLEAN),  // active
                new SqlParameter(Types.VARCHAR),  // order_by_clause
                new SqlParameter(Types.INTEGER),  // limit
                new SqlParameter(Types.INTEGER),  // offset
                new SqlOutParameter(TOTAL_RECORDS, Types.INTEGER) // output param
        );

        boolean activeParam = condition.active() == null || condition.active();

        String finalOrderByClause = orderByClause;
        Map<String, Object> result = jdbcTemplate.call(con -> {
            CallableStatement cs = con.prepareCall("{CALL sp_adm_search_user_account(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
            int i = 1;
            cs.setString(i++, condition.username());
            cs.setString(i++, condition.firstNameEn());
            cs.setString(i++, condition.lastNameEn());
            cs.setString(i++, condition.firstNameTh());
            cs.setString(i++, condition.lastNameTh());
            cs.setString(i++, condition.roleCode());
            cs.setBoolean(i++, activeParam);
            cs.setString(i++, finalOrderByClause);
            cs.setInt(i++, size);
            cs.setInt(i++, offset);
            cs.registerOutParameter(i++, Types.INTEGER); // totalRecords
            return cs;
        }, parameters);

        // Extract results
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> resultSet = (List<Map<String, Object>>) result.get(RESULT_SET_1);
        int totalRecords = (Integer) result.getOrDefault(TOTAL_RECORDS, 0);

        // mapping
        List<UserAccountDTO> list = new ArrayList<>();
        if (!CollectionUtils.isEmpty(resultSet)) {
            for (Map<String, Object> rs : resultSet) {
                list.add(new UserAccountDTO(
                        (Long) rs.get("id"),
                        (String) rs.get("username"),
                        (String) rs.get("first_name_en"),
                        (String) rs.get("last_name_en"),
                        (String) rs.get("first_name_th"),
                        (String) rs.get("last_name_th"),
                        (String) rs.get("email"),
                        (Boolean) rs.get("active_flag"),
                        (Long) rs.get("role_id"),
                        (String) rs.get("role_code"),
                        (String) rs.get("role_name"),
                        (String) rs.get("department_code")
                ));
            }

        }
        return new SearchDTO(list, totalRecords, searchVM.pageable());
    }

}
