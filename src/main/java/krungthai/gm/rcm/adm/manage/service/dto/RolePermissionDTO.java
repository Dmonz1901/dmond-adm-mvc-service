package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record RolePermissionDTO(
        RoleDTO role,
        List<PermissionDTO> permission
) {

}
