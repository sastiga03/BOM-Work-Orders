package Assignment2;

public class BOMItem
{ private Product product;
private int qty;

public BOMItem(Product product, int qty) {
this.product = product;
this.qty = qty;
}

public Product getProduct() { return product; }
public int getQty() { return qty; }

@Override
public String toString() {
return product.getName() + " x " + qty;
}
}
