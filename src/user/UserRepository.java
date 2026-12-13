package user;

import util.repository.BaseRepository;

public class UserRepository extends BaseRepository<User> {

    public User findByEmail(String userEmail) {
        return this.getStream()
                    .filter(user -> user.getEmail().equals(userEmail))
                    .findFirst()
                    .orElse(null);
    }

    public void removeRoleID(int roleID) {

        this.getStream().forEach(user -> user.removeRole(roleID));
    }

    public boolean isUniqueEmail(String email) {
        return findByEmail(email) == null;
    }

}
