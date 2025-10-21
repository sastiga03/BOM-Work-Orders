package Assignment2;


public class WorkOrder {
private int id;
private Product product;
private int qty;
private String status; 

public WorkOrder(int id, Product product, int qty) {
this.id = id; this.product = product; this.qty = qty; this.status = "Created";
}

public int getId() { return id; }
public Product getProduct() { return product; }
public int getQty() { return qty; }
public String getStatus() { return status; }

public void updateStatus(String newStatus) {
this.status = newStatus;
}

@Override
public String toString() {
return "WO#" + id + " Product: " + product.getName() + " Qty: " + qty + " Status: " + status;
}
}

