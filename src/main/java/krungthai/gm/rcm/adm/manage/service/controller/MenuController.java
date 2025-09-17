package krungthai.gm.rcm.adm.manage.service.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import krungthai.gm.rcm.adm.manage.service.business.MenuBusiness;
import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.dto.ResponseDTO;
import krungthai.gm.rcm.adm.manage.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuBusiness menuBusiness;

    @PostMapping(value = "/list")
    public ResponseDTO<List<MenuDTO>> getAllMenu() throws JsonProcessingException {
        log.debug("********* Start get menu all *********");
        List<MenuDTO> menuDTOList = menuBusiness.getAllMenu();
        log.debug("Response all menu {}", ObjectMapperUtils.writeValueAsString(menuDTOList));
        return new ResponseDTO<>(menuDTOList);
    }

}
