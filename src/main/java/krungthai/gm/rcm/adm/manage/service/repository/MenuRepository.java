package krungthai.gm.rcm.adm.manage.service.repository;

import krungthai.gm.rcm.adm.manage.service.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Long> {

	boolean existsByMenuIdAndActive(Long id, Boolean active);

	List<Menu> findByActiveTrueOrderBySortIndexAsc();
}

