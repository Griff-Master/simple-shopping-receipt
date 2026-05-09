public class Main {

    public static void main(String[] args) {

        // Variables for receipt
        String customerName = "Brian";
        String itemName = "Notebook";

        int quantity = 3;
        double pricePerItem = 120.50;

        boolean hasDiscount = true;
        double discountAmount = 0;

        // Calculating subtotal
        double subtotal = quantity * pricePerItem;

        // Applying discount if available
        if (hasDiscount) {
            discountAmount = 50.00;
        }

        // Calculating final amount
        double finalAmount = subtotal - discountAmount;

        // Printing receipt
        System.out.println("-------SHOPPING RECEIPT -------");
        System.out.println("Customer        : " + customerName);
        System.out.println("Item            : " + itemName);
        System.out.println("Quantity        : " + quantity);
        System.out.println("Price per item  : " + pricePerItem);
        System.out.println("Subtotal        : " + subtotal);
        System.out.println("Discount applied: " + hasDiscount);
        System.out.println("Discount amount : " + discountAmount);
        System.out.println("Final amount    : " + finalAmount);

        // ---------------- BONUS CHALLENGE ----------------

        System.out.println("\n--------LOGIN ELIGIBILIty-------");

        // Variables for login check
        boolean isAccountActive = true;
        boolean isPasswordCorrect = true;
        int loginAttempts = 2;


        boolean canLogin =
                isAccountActive &&
                        isPasswordCorrect &&
                        loginAttempts < 3;

        // Print result
        System.out.println("Account active  : " + isAccountActive);
        System.out.println("Password correct: " + isPasswordCorrect);
        System.out.println("Login attempts  : " + loginAttempts);
        System.out.println("Can user login  ? " + canLogin);
    }
}
