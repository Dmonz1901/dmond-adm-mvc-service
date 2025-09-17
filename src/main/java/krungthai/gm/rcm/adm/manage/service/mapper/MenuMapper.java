package krungthai.gm.rcm.adm.manage.service.mapper;

import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.model.Menu;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MenuMapper {

    MenuDTO menuToMenuDto(Menu menu);

    List<MenuDTO> menuToMenuDto(List<Menu> menu);

}

