package Assignment2;


public class Product
{ private int id; private String name; private int stockQty;

public Product(int id, String name, int stockQty) {
this.id = id;
this.name = name;
this.stockQty = stockQty;
}

public int getId() { return id; }
public String getName() { return name; }
public int getStockQty() { return stockQty; }

public void increaseStock(int qty) { stockQty += qty; }
public void decreaseStock(int qty) { stockQty -= qty; }
@Override
public String toString() {
return id + " - " + name + " (Stock: " + stockQty + ")";
}
}