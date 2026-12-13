package user;

import util.list.ErrorMessageList;
import util.repository.BaseRepository;
import util.status.LogicException;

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

    public void changeUserEmail(User user, String newEmail) {

        if(findByEmail(newEmail) != null)
            throw new LogicException(ErrorMessageList.fieldNotUnique("User", "email", user.getEmail()));

        user.setEmail(newEmail);
    }

}
