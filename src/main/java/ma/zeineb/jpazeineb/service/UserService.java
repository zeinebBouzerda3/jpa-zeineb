package ma.zeineb.jpazeineb.service;

import ma.zeineb.jpazeineb.entities.Role;
import ma.zeineb.jpazeineb.entities.User;

public interface UserService {
    User addNewUser(User user);
    Role addNewRole(Role role);
    User findUserByUserName(String userName);
    Role findRoleByRoleName(String roleName);
    void addRoleToUser(String username, String roleName);
    User authenticate(String username, String password);

}
