package Assignment2;
import java.util.*;

public class MaterialIssue {
private int id;
private WorkOrder workOrder;
private Warehouse warehouse;
private Map<Product, Integer> issuedItems;

public MaterialIssue(int id, WorkOrder workOrder, Warehouse warehouse) {
this.id = id; this.workOrder = workOrder; this.warehouse = warehouse;
this.issuedItems = new HashMap<>();
}

public void issueMaterial(Product product, int qty)
{ warehouse.removeStock(product, qty); issuedItems.put(product, qty);
}

public void showIssuedMaterials() {
System.out.println("Issued Materials for WO#" + workOrder.getId() + ":");
for (Product p : issuedItems.keySet())
{ System.out.println(p.getName() + " -> " + issuedItems.get(p));
}
}
}

