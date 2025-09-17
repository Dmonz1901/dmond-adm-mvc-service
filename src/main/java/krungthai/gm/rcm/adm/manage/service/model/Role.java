package krungthai.gm.rcm.adm.manage.service.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="tb_m_adm_role")
public class Role extends BaseModel  {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long roleId;
	
	@Column(name = "role_code")
	private String roleCode;
	
	@Column(name = "role_name")
	private String roleName;

	@Column(name = "default_menu_id")
	private Long defaultMenuId;
	
	@Column(name = "active_flag")
	private Boolean active;
	
	@OneToMany(
	        cascade = CascadeType.ALL,
	        mappedBy = "role"
	)
	@JsonBackReference
	@ToString.Exclude
	private List<UserAccount> userAccounts = new ArrayList<>();

	@OneToMany(
			cascade = CascadeType.ALL,
			mappedBy = "role"
	)
	@JsonBackReference
	@ToString.Exclude
	private List<Permission> permissions = new ArrayList<>();

}
