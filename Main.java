
public class Main {

    public static void main(String[] args) {

        Actor admin = new Actor(
            "ADMIN-001",
            "John",
            ActorRole.ADMIN
        );

        VendingMachine vendingMachine = new VendingMachine();

        Product pepsi = new Product("P001", "Pepsi", 10.0);
        Product chips = new Product("P002", "Chips", 15.0);
        Product chocolate = new Product("P003", "Chocolate", 20.0);

        vendingMachine.addProduct(0, pepsi, admin);
        vendingMachine.addProduct(1, chips, admin);
        vendingMachine.addProduct(2, chocolate, admin);

        vendingMachine.selectProduct(0);

        vendingMachine.insertMoney(20.0);

        vendingMachine.dispenseProduct();
    }
}
