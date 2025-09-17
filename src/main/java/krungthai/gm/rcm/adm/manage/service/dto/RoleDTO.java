package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record RoleDTO(
        Long roleId,
        String roleCode,
        String roleName,
        Long defaultMenuId,
        Boolean active
) {

}
