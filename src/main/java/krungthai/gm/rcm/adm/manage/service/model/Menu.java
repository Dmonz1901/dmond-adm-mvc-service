package krungthai.gm.rcm.adm.manage.service.model;

import jakarta.persistence.*;
import krungthai.gm.rcm.adm.manage.service.common.enums.Action;
import krungthai.gm.rcm.adm.manage.service.utils.ActionSetConverter;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="tb_m_adm_menu")
public class Menu extends BaseModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long menuId;
	
	@Column(name = "menu_code")
	private String menuCode;
	
	@Column(name = "menu_name")
	private String menuName;

	@Column(name = "menu_path")
	private String menuPath;

	@Column(name = "menu_type")
	private String menuType;
	
	@Column(name = "sort_index")
	private String sortIndex;
	
	@Column(name = "ref_menu_id")
	private Long refMenuId;

	@Column(name = "active_flag")
	private boolean active;

	@Convert(converter = ActionSetConverter.class)
	@Column(name = "action_option")
	private Set<Action> actionCode;

}
