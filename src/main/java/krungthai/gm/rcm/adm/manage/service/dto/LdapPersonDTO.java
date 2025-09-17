package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class LdapPersonDTO {

    private String username;
    @JsonIgnore
    private String password;
    private String titleNameEn;
    private String firstNameEn;
    private String lastNameEn;
    private String titleNameTh;
    private String firstNameTh;
    private String lastNameTh;
    private String birthDate;
    private String position;
    private String email;
    private String updateDate;
    private String departmentCode;
    private String role;

    public LdapPersonDTO() {
        super();
    }

    public LdapPersonDTO(String username) {
        super();
        this.username = username;
    }

}
