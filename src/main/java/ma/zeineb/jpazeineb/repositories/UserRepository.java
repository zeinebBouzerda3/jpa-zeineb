package ma.zeineb.jpazeineb.repositories;

import ma.zeineb.jpazeineb.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByUsername(String username);
}
