package ma.zeineb.jpazeineb.service;

import lombok.AllArgsConstructor;
import ma.zeineb.jpazeineb.entities.Role;
import ma.zeineb.jpazeineb.entities.User;
import ma.zeineb.jpazeineb.repositories.RoleRepository;
import ma.zeineb.jpazeineb.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private RoleRepository roleRepository;

    @Override
    public User addNewUser(User user) {
        user.setUserId(UUID.randomUUID().toString());

        return userRepository.save(user);
    }

    @Override
    public Role addNewRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public User findUserByUserName(String userName) {
        return userRepository.findByUsername(userName);
    }

    @Override
    public Role findRoleByRoleName(String roleName) {
        return roleRepository.findByRoleName(roleName);
    }

    @Override
    public void addRoleToUser(String username, String roleName) {
        User user = findUserByUserName(username);
        Role role = findRoleByRoleName(roleName);

        if (user != null && role != null) {
            user.getRoles().add(role);
            role.getUsers().add(user);
        }
    }
    @Override
    public User authenticate(String username, String password) {
        User user = findUserByUserName(username);
        if(user != null) throw new RuntimeException("Bad credentials");
        if(user.getPassword().equals(password)){
            return user;
        }
        throw new RuntimeException("Bad credentials");
    }
}