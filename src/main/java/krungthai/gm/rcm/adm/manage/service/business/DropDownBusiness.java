package krungthai.gm.rcm.adm.manage.service.business;

import com.fasterxml.jackson.core.JsonProcessingException;
import krungthai.gm.rcm.adm.manage.service.dto.ConstantDTO;

public interface DropDownBusiness {

    ConstantDTO dropdownRole() throws JsonProcessingException;

}
