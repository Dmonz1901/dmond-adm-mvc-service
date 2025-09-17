package krungthai.gm.rcm.adm.manage.service.model;

import jakarta.persistence.*;
import krungthai.gm.rcm.adm.manage.service.common.enums.Action;
import krungthai.gm.rcm.adm.manage.service.utils.ActionSetConverter;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Getter
@Setter
@ToString
@Entity
@Table(name = "tb_m_adm_permission")
public class Permission extends BaseModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long permissionId;

	@Convert(converter = ActionSetConverter.class)
	@Column(name = "action_code")
	private Set<Action> actionCode;

	@ManyToOne(targetEntity = Menu.class)
	@JoinColumn(name = "menu_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_permission_menu_id"))
	private Menu menu;

	@ManyToOne(targetEntity = Role.class)
	@JoinColumn(name = "role_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_permission_role_id"))
	private Role role;
}
