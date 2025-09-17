package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MeUserAccountDTO {

	private String username;

	private String firstNameEn;

	private String lastNameEn;

	private String firstNameTh;

	private String lastNameTh;

	private String shortName;

	private Long roleId;

	private String roleName;

	private String roleCode;

	private String defaultMenuPath;

	private String email;

	private boolean active;

	private List<String> permissions;

	private List<MenuDTO>  mainMenu;

	private List<MenuDTO>  screenMenu;


}
