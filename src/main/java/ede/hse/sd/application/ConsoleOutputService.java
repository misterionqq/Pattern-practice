package ede.hse.sd.application;

import org.springframework.stereotype.Service;

@Service
public class ConsoleOutputService {
    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMenu() {
        System.out.println("\nChoose an action:");
        System.out.println("--- Bank Accounts ---");
        System.out.println("1. Create Bank Account");
        System.out.println("2. List Bank Accounts");
        System.out.println("3. Update Bank Account");
        System.out.println("4. Delete Bank Account");
        System.out.println("--- Categories ---");
        System.out.println("5. Create Category");
        System.out.println("6. List Categories");
        System.out.println("7. Update Category");
        System.out.println("8. Delete Category");
        System.out.println("--- Operations ---");
        System.out.println("9. Create Operation");
        System.out.println("10. List Operations");
        System.out.println("11. Update Operation");
        System.out.println("12. Delete Operation");
        System.out.println("--- Analytics ---");
        System.out.println("13. Analytics");
        System.out.println("--- Import/Export Data ---");
        System.out.println("14. Import/Export Data");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
}