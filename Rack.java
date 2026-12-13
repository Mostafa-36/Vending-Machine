import java.util.Queue;
import java.util.LinkedList;

/**
 * Rack
 */
public class Rack {

    private Queue<Product> productQueue;

    public Rack() {
        productQueue = new LinkedList<>();
    }

    public Product peekProduct() {
        return productQueue.peek();
    }

    public void enqueueProduct(Product product) {
        productQueue.offer(product);
    }

    public void dequeueProduct() {
        productQueue.poll();
    }

    public void clear() {
        productQueue.clear();
    }
}