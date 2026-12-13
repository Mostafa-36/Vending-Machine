/**
 * MachineState
 */
public interface MachineState {

    void selectProduct(VendingMachine context, int rackNumber);

    void insertMoney(VendingMachine context, double amount);

    void dispenseProduct(VendingMachine context);
}