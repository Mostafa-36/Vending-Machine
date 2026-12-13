/**
 * VendingMachine
 */
public class VendingMachine {

    private Rack[] racks;
    private double insertedMoney;
    private Product selectedProduct;
    private int selectedRack;
    private MachineState machineState;

    public VendingMachine() {
        this.insertedMoney = 0.0;
        this.selectedProduct = null;
        this.selectedRack = -1;
        this.machineState = new IdelState();

        this.racks = new Rack[10];

        for (int i = 0; i < 10; i++) {
            racks[i] = new Rack();
        }
    }

    public void selectProduct(int rackNumber) {
        this.machineState.selectProduct(this, rackNumber);
    }

    public void insertMoney(double amount) {
        this.machineState.insertMoney(this, amount);
    }

    public void dispenseProduct() {
        this.machineState.dispenseProduct(this);
    }

    public void refundMoney(double amount) {
        System.out.println("Refunding " + amount);
    }

    public void setMachineState(MachineState machineState) {
        this.machineState = machineState;
    }

    public double deductProductPrice(double amount) {
        return amount - this.selectedProduct.getProductPrice();
    }

    public void setSelectedProduct(int rackNumber) {
        if (rackNumber >= 0 && rackNumber < racks.length) {
            this.selectedProduct = this.racks[rackNumber].peekProduct();
            this.selectedRack = rackNumber;
        }
    }

    public void displayErrorMessage() {
        System.out.println("Not enough money!");
    }

    public void reset() {
        this.insertedMoney = 0.0;
        this.selectedRack = -1;
        this.machineState = new IdelState();
        this.selectedProduct = null;
        return ;
    }

    public void deleteProduct(int rackNumber, Actor admin) {
        if(admin.getActorRole() != ActorRole.ADMIN) return;
        
        if (rackNumber >= 0 && rackNumber < racks.length) {
            this.racks[rackNumber].dequeueProduct();
        }
    }

    public void addProduct(int rackNumber, Product product, Actor admin) {
        if(admin.getActorRole() != ActorRole.ADMIN) return;

        if (rackNumber >= 0 && rackNumber < racks.length) {
            this.racks[rackNumber].enqueueProduct(product);
        }
    }

    public void clearRack(int rackNumber, Actor admin) {
        if(admin.getActorRole() != ActorRole.ADMIN) return;
        
        if (rackNumber >= 0 && rackNumber < racks.length) {
            this.racks[rackNumber].clear();
        }
    }

    public void addProductPriceToInsertedMoney() {
        this.insertedMoney += this.selectedProduct.getProductPrice();
    }

    public void deleteDespinedProduct() {
        this.racks[this.selectedRack].dequeueProduct();
    }

    public boolean hasSelectedProduct() {
        return this.selectedProduct != null;
    }
}
