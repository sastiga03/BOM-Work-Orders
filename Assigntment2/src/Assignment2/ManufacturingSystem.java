package Assignment2;
import java.util.*;

public class ManufacturingSystem {
private static Scanner sc = new Scanner(System.in);

public static void main(String[] args)
{ 
	Warehouse warehouse = new Warehouse();
		List<Product> products = new ArrayList<>(); List<WorkOrder> workOrders = new ArrayList<>();

		while (true)
		{ System.out.println("\n===== MENU=====");
		 System.out.println("1. Add Product");
		System.out.println("2. Create Work Order"); System.out.println("3. Issue Materials"); System.out.println("4. Report Production"); System.out.println("5. Stock Summary"); System.out.println("6. Exit"); System.out.print("Enter choice: ");
		int ch = sc.nextInt();

		switch (ch) {
		case 1:
		System.out.print("Enter Product ID: ");
		int id = sc.nextInt(); sc.nextLine();
		System.out.print("Enter Product Name: "); String name = sc.nextLine(); System.out.print("Enter Initial Stock: "); int qty = sc.nextInt();
		Product p = new Product(id, name, qty); products.add(p);
		warehouse.addStock(p, qty);
		break;

		case 2:
		System.out.print("Enter Work Order ID: "); int woId = sc.nextInt(); System.out.print("Enter Product Index: "); for (int i = 0; i < products.size(); i++) {
		System.out.println(i + ": " + products.get(i));
		}
		int idx = sc.nextInt(); System.out.print("Enter Quantity: "); 
		int woQty = sc.nextInt();
		WorkOrder wo = new WorkOrder(woId, products.get(idx), woQty);
		workOrders.add(wo);
		System.out.println("Created: " + wo);
		break;

		case 5: warehouse.showStock(); break;

		case 6: System.out.println("Exiting..."); return;

		default:
		System.out.println("Feature not yet implemented.");
		}
		}
		}
		}