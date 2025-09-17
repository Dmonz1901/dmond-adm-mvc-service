package krungthai.gm.rcm.adm.manage.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConstantDTO extends BaseDTO {

    private Object constants;

    public ConstantDTO(Object constants) {
        this.constants = constants;
    }
}
