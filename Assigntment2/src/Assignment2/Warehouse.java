package Assignment2;

import java.util.*;

public class Warehouse {
private Map<Product, Integer> stock = new HashMap<>();

public void addStock(Product product, int qty)
{ stock.put(product, stock.getOrDefault(product, 0) + qty);
}

public void removeStock(Product product, int qty)
{ if (stock.containsKey(product))
{ stock.put(product, stock.get(product) - qty);
}
}

public void showStock() {
System.out.println("---- Stock Summary	");
for (Product p : stock.keySet())
{ System.out.println(p.getName() + ": " + stock.get(p));
}
}
}
