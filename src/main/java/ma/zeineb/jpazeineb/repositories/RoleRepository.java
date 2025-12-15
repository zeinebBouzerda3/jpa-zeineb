package ma.zeineb.jpazeineb.repositories;

import ma.zeineb.jpazeineb.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRoleName(String name);
}
