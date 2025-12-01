import model.CreateAccount;
import service.MenuService;

public class Main {
    public static void main(String[] args) throws Exception {
        //Display's a welcome message "Welcome to Digital Bank"
        System.out.println("\n===============================");
        System.out.println("     🏚️ Welcome to Digital Bank ");
        System.out.println("===============================\n");

        //Menu service object is created for displaying option's of operation's can be performed
        MenuService menuService = new MenuService();
        menuService.menuService(); // Calling menu service method


    }
}
