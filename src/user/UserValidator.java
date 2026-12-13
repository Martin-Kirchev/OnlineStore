package user;

import util.validator.BaseValidator;
import util.list.RegexList;

public class UserValidator extends BaseValidator<User> {

    @Override
    public boolean validate(User user) {

        return isNotNull(user) &&
                validateField(user.getId()) &&
                validateField(user.getFirstName(), RegexList.userName) &&
                validateField(user.getLastName(), RegexList.userName)&&
                validateField(user.getAddress(), RegexList.userAddress)&&
                validateField(user.getEmail(), RegexList.userEmail)&&
                validateField(user.getPassword(), RegexList.userPassword);
    }

}