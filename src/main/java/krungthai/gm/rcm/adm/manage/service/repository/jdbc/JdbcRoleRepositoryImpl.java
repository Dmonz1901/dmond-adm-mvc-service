package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchConditionRoleVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchRoleVM;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SortDTO;
import krungthai.gm.rcm.adm.manage.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.*;
import java.util.stream.Collectors;

import static krungthai.gm.rcm.adm.manage.service.common.JdbcConstants.*;
import static krungthai.gm.rcm.adm.manage.service.common.JdbcConstants.TOTAL_RECORDS;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcRoleRepositoryImpl implements JdbcRoleRepository {

    private final JdbcTemplate jdbcTemplate;

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public List<RoleDTO> findAll() {
        List<RoleDTO> roleDTOList;
        try {
            String sql = """
                    SELECT
                        id,
                        role_code,
                        role_name,
                        default_menu_id,
                        active_flag
                    FROM tb_m_adm_role
                    WHERE active_flag = true
                    """;

            roleDTOList = jdbcTemplate.query(sql, new RoleDTORowMapper());
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
        return roleDTOList;
    }

    private static class RoleDTORowMapper implements RowMapper<RoleDTO> {
        @Override
        public RoleDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new RoleDTO(
                    rs.getLong("id"),
                    rs.getString("role_code"),
                    rs.getString("role_name"),
                    rs.getLong("default_menu_id"),
                    rs.getBoolean("active_flag")
            );
        }
    }

    @Override
    public SearchDTO searchRole(SearchRoleVM searchVM) {
        SearchConditionRoleVM condition = searchVM.condition();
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
            CallableStatement cs = con.prepareCall("{CALL sp_adm_search_roles(? , ? , ?, ?, ?, ?)}");
            int i = 1;
            cs.setString(i++, condition.roleName());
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
        List<RoleDTO> list = new ArrayList<>();
        if (!CollectionUtils.isEmpty(resultSet)) {
            for (Map<String, Object> rs : resultSet) {
                list.add(new RoleDTO(
                        (Long) rs.get("id"),
                        (String) rs.get("role_code"),
                        (String) rs.get("role_name"),
                        (Long) rs.get("default_menu_id"),
                        (Boolean) rs.get("active_flag")
                ));
            }

        }
        return new SearchDTO(list, totalRecords, searchVM.pageable());
    }

}
