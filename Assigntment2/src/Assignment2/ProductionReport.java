package Assignment2;

public class ProductionReport {
private int id;
private WorkOrder workOrder;
private int yield;

public ProductionReport(int id, WorkOrder workOrder, int yield) {
this.id = id; this.workOrder = workOrder; this.yield = yield;
}

public void updateWarehouse(Warehouse warehouse)
{ workOrder.getProduct().increaseStock(yield); warehouse.addStock(workOrder.getProduct(), yield);
}

@Override
public String toString() {
return "Production Report #" + id + " WO#" + workOrder.getId() + " Yield: " + yield;
}
}