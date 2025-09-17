package krungthai.gm.rcm.adm.manage.service.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAccountDTO {

    private Long userId;

    @JsonIgnore
    private String password;

    private String username;

    private String firstNameEn;

    private String lastNameEn;

    private String firstNameTh;

    private String lastNameTh;

    private String email;

    private boolean active;

    private Long roleId;

    private String roleCode;

    private String roleName;

    private String defaultMenuPath;

    @JsonIgnore
    private String createdBy;

    @JsonIgnore
    private Date createdDate;

    @JsonIgnore
    private String updatedBy;

    @JsonIgnore
    private Date updatedDate;

    private String departmentCode;
    
    private boolean admin;

    public UserAccountDTO(Long userId, String username, String firstNameEn, String lastNameEn, String firstNameTh, String lastNameTh, String email, boolean active, Long roleId, String roleCode, String roleName, String departmentCode) {
        this.userId = userId;
        this.username = username;
        this.firstNameEn = firstNameEn;
        this.lastNameEn = lastNameEn;
        this.firstNameTh = firstNameTh;
        this.lastNameTh = lastNameTh;
        this.email = email;
        this.active = active;
        this.roleId = roleId;
        this.roleCode = roleCode;
        this.roleName = roleName;
        this.departmentCode = departmentCode;
    }

}
