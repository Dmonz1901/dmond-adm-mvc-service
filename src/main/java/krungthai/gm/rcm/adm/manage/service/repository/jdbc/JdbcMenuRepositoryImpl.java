package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.common.enums.Action;
import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcMenuRepositoryImpl implements JdbcMenuRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<MenuDTO> getMainMenu() {
        List<MenuDTO> menuDTOList;
        try {
            String sql = """
                    SELECT
                        m.id AS menu_id, m.menu_code, m.menu_name, m.menu_type, m.menu_path, m.sort_index, m.active_flag, m.ref_menu_id, m.action_option AS action_code \s
                    FROM
                        tb_m_adm_menu m
                    WHERE
                         m.ref_menu_id IS NULL AND m.active_flag = true
                    UNION
                    SELECT\s
                        m.id AS menu_id, m.menu_code, m.menu_name, m.menu_type, m.menu_path, m.sort_index, m.active_flag, m.ref_menu_id, m.action_option AS action_code \s
                    FROM
                        tb_m_adm_menu m
                    WHERE
                        EXISTS (
                            SELECT 1
                            FROM tb_m_adm_menu sub
                            WHERE sub.ref_menu_id = m.id
                              AND sub.ref_menu_id IS NOT NULL
                        )
                        AND m.active_flag = true;
                    """;

            menuDTOList = jdbcTemplate.query(sql, (rs, rowNum) -> new MenuDTO(rs.getLong("menu_id"), rs.getString("menu_code"), rs.getString("menu_name"), rs.getString("menu_path"), rs.getString("menu_type"), rs.getString("sort_index"), rs.getLong("ref_menu_id"), rs.getBoolean("active_flag"), mapActionCode(rs.getString("action_code"))));
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }

        return menuDTOList.isEmpty() ? null : menuDTOList;
    }

    private static void logError(String message) {
        log.error("JDBC Exception occurred: {}", message);
    }

    @Override
    public List<MenuDTO> getScreenMenu() {
        List<MenuDTO> menuDTOList;
        try {
        String sql = """
                SELECT m.id AS menu_id ,m.menu_code ,m.menu_name ,m.menu_type , m.menu_path ,m.sort_index, m.active_flag ,m.ref_menu_id , m.action_option as action_code
                FROM tb_m_adm_menu m
                WHERE m.ref_menu_id IS NOT NULL AND m.active_flag = true
                """;

            menuDTOList = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new MenuDTO(
                        rs.getLong("menu_id"),
                        rs.getString("menu_code"),
                        rs.getString("menu_name"),
                        rs.getString("menu_path"),
                        rs.getString("menu_type"),
                        rs.getString("sort_index"),
                        rs.getLong("ref_menu_id"),
                        rs.getBoolean("active_flag"),
                        mapActionCode(rs.getString("action_code"))
                )
        );

        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }

        return menuDTOList.isEmpty() ? null : menuDTOList;
    }

    private Set<Action> mapActionCode(String actionCode) {
        if (actionCode == null || actionCode.isEmpty()) {
            return new HashSet<>(); // Or return an empty set if preferred
        }
        return Stream.of(actionCode.split(","))
                .map(Action::valueOf) // Assumes Action enum has corresponding values
                .collect(Collectors.toSet());
    }
}
