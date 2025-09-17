package krungthai.gm.rcm.adm.manage.service.business;

import com.fasterxml.jackson.core.JsonProcessingException;
import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;

import java.util.List;

public interface MenuBusiness {

    List<MenuDTO> getAllMenu() throws JsonProcessingException;

}
