package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import krungthai.gm.rcm.adm.manage.service.common.enums.Action;

import java.util.Set;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PermissionDTO(
        Long permissionId,
        Long menuId,
        String menuCode,
        String menuName,
        String menuPath,
        String menuType,
        String sortIndex,
        Long refMenuId,
        Set<Action> actionCode
) {

}
