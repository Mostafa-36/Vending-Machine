/**
 * IdelState
 */
public class IdelState implements MachineState {

    @Override
    public void selectProduct(VendingMachine context, int rackNumber) {

        context.setSelectedProduct(rackNumber);

        if (!context.hasSelectedProduct()) {
            System.out.println("No product available on this rack.");
            return;
        }

        System.out.println("Selecting product...");
        context.setMachineState(new MoneyInsertedState());
    }

    @Override
    public void insertMoney(VendingMachine context, double amount) {
        System.out.println("Please select a product first.");
    }

    @Override
    public void dispenseProduct(VendingMachine context) {
        System.out.println("Please select a product first.");
    }
}