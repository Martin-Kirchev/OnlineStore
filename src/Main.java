import command.StoreService;
import role.Role;
import user.User;

void main() {


    StoreService manager = StoreService.getInstance();

    User u1 = new User("Ivan", "Ivanov", "Sofia", "1test123@gmail.com", "123456789");
    User u2 = new User("Ivan", "Ivanov", "Sofia", "2test123@gmail.com", "123456789");
    User u3 = new User("Ivan", "Ivanov", "Sofia", "3test123@gmail.com", "123456789");
    User u4 = new User("Ivan", "Ivanov", "Sofia", "4test123@gmail.com", "123456789");

    Role r1 = new Role("1role");
    Role r2 = new Role("2role");
    Role r3 = new Role("3role");
    Role r4 = new Role("4role");

    manager.registerAccount(u1);
    manager.createAccountRole(u1, r1);
    manager.createAccountRole(u1, r2);

    manager.viewAccountInfo(u1);
    manager.viewAllAccountsInfo();

}
