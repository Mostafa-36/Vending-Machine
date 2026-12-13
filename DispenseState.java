/**
 * DispenseState
 */
public class DispenseState implements MachineState {

    @Override
    public void selectProduct(VendingMachine context, int rackNumber) {
        System.out.println("Please wait. The product is being dispensed.");
    }

    @Override
    public void insertMoney(VendingMachine context, double amount) {
        System.out.println("Please wait. The product is being dispensed.");
    }

    @Override
    public void dispenseProduct(VendingMachine context) {
        context.deleteDespinedProduct();
        System.out.println("Dispensing product...");
        System.out.println("Thank you for your purchase!");
        context.reset();
    }
}