package krungthai.gm.rcm.adm.manage.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DropDownDTO<R, T> {
    private String label;
    private R value;
    private T obj;
}
