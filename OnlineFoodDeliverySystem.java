class FoodItem {
    int itemId;
    String itemName;
    double price;
    int quantity;

    // Constructor
    FoodItem(int itemId, String itemName, double price, int quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Calculate amount
    double calculateAmount() {
        return price * quantity;
    }

    // Display item details
    void displayItemDetails() {
        System.out.println("Item Name : " + itemName);
        System.out.println("Price     : " + price);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Amount    : " + calculateAmount());
        System.out.println();
    }
}

class Customer {
    int customerId;
    String customerName;
    String mobileNumber;

    // Constructor
    Customer(int customerId, String customerName, String mobileNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
    }

    // Display customer details
    void displayCustomerDetails() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Mobile Number : " + mobileNumber);
        System.out.println();
    }
}

public class OnlineFoodDeliverySystem {
    public static void main(String[] args) {

        // Creating 4 FoodItem objects
        FoodItem item1 = new FoodItem(101, "Burger", 120, 2);
        FoodItem item2 = new FoodItem(102, "Pizza", 300, 1);
        FoodItem item3 = new FoodItem(103, "Pasta", 180, 2);
        FoodItem item4 = new FoodItem(104, "Cold Drink", 50, 3);

        // Creating 2 Customer objects
        Customer customer1 = new Customer(1, "Rahul Sharma", "9876543210");
        Customer customer2 = new Customer(2, "Priya Verma", "9876501234");

        // Display customer details
        customer1.displayCustomerDetails();

        System.out.println("----------- Order Summary -----------");

        // Display item details
        item1.displayItemDetails();
        item2.displayItemDetails();
        item3.displayItemDetails();
        item4.displayItemDetails();

        // Calculate total bill
        double totalBill = 0;
        totalBill += item1.calculateAmount();
        totalBill += item2.calculateAmount();
        totalBill += item3.calculateAmount();
        totalBill += item4.calculateAmount();

        System.out.println("-------------------------------------");
        System.out.println("Total Bill : " + totalBill);
        System.out.println("-------------------------------------");
    }
}
