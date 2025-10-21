package Assignment2;

import java.util.*;

public class BOM {
private Product product; 
private List<BOMItem> items;


public BOM(Product product)
{ this.product = product;
this.items = new ArrayList<>();
}

public void addItem(Product comp, int qty)
{ items.add(new BOMItem(comp, qty));
}

public List<BOMItem> getItems() {
return items;
}

public Product getProduct() {
return product;
}

@Override
public String toString() {
return "BOM for " + product.getName() + " -> " + items;
}
}
