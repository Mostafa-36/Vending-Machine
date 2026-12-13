/**
 * MoneyInsertedState
 */
public class MoneyInsertedState implements MachineState {

    @Override
    public void selectProduct(VendingMachine context, int rackNumber) {
        System.out.println("A product has already been selected.");
    }

    @Override
    public void insertMoney(VendingMachine context, double amount) {
        double remainingBalance = context.deductProductPrice(amount);

        if (remainingBalance < 0) {
            context.refundMoney(amount);
            context.displayErrorMessage();
            context.reset();
            return;
        }

        if (remainingBalance > 0) {
            context.refundMoney(remainingBalance);
        }

        System.out.println("Inserting money...");

        context.addProductPriceToInsertedMoney();

        context.setMachineState(new DispenseState());

        context.dispenseProduct();
    }

    @Override
    public void dispenseProduct(VendingMachine context) {
        System.out.println("Please insert money first.");
    }
}