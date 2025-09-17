package krungthai.gm.rcm.adm.manage.service.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import krungthai.gm.rcm.adm.manage.service.business.DropDownBusiness;
import krungthai.gm.rcm.adm.manage.service.dto.ConstantDTO;
import krungthai.gm.rcm.adm.manage.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/dropdown")
public class DropDownController {

    private final DropDownBusiness dropDownBusiness;

    @PostMapping(value = "/role")
    public ConstantDTO dropdownRole() throws JsonProcessingException {
        log.debug("********* Start get dropdown role *********");
        ConstantDTO constantDTO = dropDownBusiness.dropdownRole();
        log.debug("Response dropdown role {}", ObjectMapperUtils.writeValueAsString(constantDTO));
        return constantDTO;
    }

}
