import java.util.Scanner;
import java.util.Random;

public class vendorView {
        
        private static Thread customerThread = null;
        private static volatile boolean generatingCustomers = false;
	public static void display(Scanner input, Store[] stores) {
		clearscreen();
		System.out.println("TEST: vendor view is running");
		int choice;

		do {

			System.out.println("\n======================================");
			System.out.println("            VENDOR DASHBOARD");
			System.out.println("======================================");

			System.out.println("[1] Select My Store");
			System.out.println("[2] View All Stores");
			System.out.println("[3] Back to Main Menu");

			System.out.print("Enter your choice: ");
			choice = input.nextInt();
			input.nextLine();

			switch (choice) {

			case 1:
				selectStore(input, stores);
				break;

			case 2:
				viewAllStores(stores);
				break;

			case 3:
				System.out.println("Returning to Main Menu...");
				break;

			default:
				System.out.println("Invalid choice.");
			}

		} while (choice != 3);

	}

	public static void selectStore(Scanner input, Store[] stores) {

		System.out.println("\n========== SELECT STORE ==========");

		for (int i = 0; i < stores.length; i++) {
			System.out.println(
			    "[" + (i + 1) + "] " + stores[i].getName()
			);
		}

		System.out.println("[0] Back");

		System.out.print("Select store: ");
		int choice = input.nextInt();
		input.nextLine();

		if (choice == 0) {
			return;
		}

		if (choice >= 1 && choice <= stores.length) {

			Store selectedStore = stores[choice - 1];

			manageStore(input, selectedStore);

		} else {
			System.out.println("Invalid store selection.");
		}

	}


public static void manageStore(Scanner input, Store store) {

    int choice;

    do {
        clearscreen();

        System.out.println("\n======================================");
        System.out.println("          " + store.getName().toUpperCase());
        System.out.println("======================================");

        System.out.println("Store Status: " +
            (store.isOpen() ? "OPEN" : "CLOSED"));

        System.out.println("\n[1] View Store Information");
        System.out.println("[2] View Menu");
        System.out.println("[3] Manage Menu");
        System.out.println("[4] View Sales");
        System.out.println("[5] Open Store");
        System.out.println("[6] Close Store");
        System.out.println("[7] Back");

        System.out.print("\nEnter choice: ");
        choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:
                System.out.println("\nStore: " + store.getName());
                System.out.println("Floor: " + store.getFloor());
                System.out.println("Delivery Rate: " + store.getDeliveryRate());

                System.out.println("\nPress Enter to return...");
                input.nextLine();
                break;

            case 2:
                viewMenu(store);

                System.out.println("\nPress Enter to return...");
                input.nextLine();
                break;

            case 3:
                manageMenu(input, store);
                break;

            case 4:
                viewSales(store);

                System.out.println("\nPress Enter to return...");
                input.nextLine();
                break;

            case 5:
                if (!store.isOpen()) {
                    store.openStore();
                    startCustomerGeneration(store);
                    System.out.println("Store is now OPEN!");
                } else {
                    System.out.println("Store is already OPEN.");
                }

                input.nextLine();
                break;

            case 6:
                if (store.isOpen()) {
                    store.closeStore();

                    generatingCustomers = false;

                    if (customerThread != null) {
                        customerThread.interrupt();
                    }

                    System.out.println("Store is now CLOSED!");
                } else {
                    System.out.println("Store is already CLOSED.");
                }

                input.nextLine();
                break;

            case 7:
                System.out.println("Returning to Vendor Dashboard...");
                break;

            default:
                System.out.println("Invalid choice.");
                input.nextLine();
        }

    } while (choice != 7);
}


	public static void viewAllStores(Store[] stores) {
		clearscreen();
		System.out.println("\n========== ALL STORES ==========");

		for (Store store : stores) {
			System.out.println(
			    store.getName() + " - Floor " + store.getFloor()
			);
		}

	}

	public static void viewMenu(Store store) {

		clearscreen();

		System.out.println("\n========== STORE MENU ==========");

		MenuItem[] menu = store.getMenu();

		if (menu == null || menu.length == 0) {
			System.out.println("No menu items available.");
			return;
		}

		System.out.printf("%-5s %-20s %-12s %-10s %-12s%n",
		                  "No.", "Item", "Price", "Stock", "Sold");

		System.out.println("------------------------------------------------------------");

		for (int i = 0; i < menu.length; i++) {

			System.out.printf("%-5d %-20s PHP %-9.2f %-10d %-12d%n",
			                  i + 1,
			                  menu[i].getName(),
			                  menu[i].getPrice(),
			                  menu[i].getStock(),
			                  menu[i].getQuantitySold());
		}
	}

	public static void manageMenu(Scanner input, Store store) {

		int choice;

		do {
			clearscreen();

			System.out.println("\n========== MANAGE MENU ==========");
			System.out.println("[1] Add Menu Item");
			System.out.println("[2] Edit Menu Item");
			System.out.println("[3] Delete Menu Item");
			System.out.println("[4] Add Stock");
			System.out.println("[5] Back");

			System.out.print("Enter choice: ");
			choice = input.nextInt();
			input.nextLine();

			switch (choice) {

			case 1:

				System.out.print("Enter item name: ");
				String name = input.nextLine();

				System.out.print("Enter price: ");
				double price = input.nextDouble();

				System.out.print("Enter stock: ");
				int stock = input.nextInt();
				input.nextLine();

				store.addMenuItem(
				    new MenuItem(name, price, stock)
				);

				System.out.println("Menu item added!");
				break;

			case 2:

				viewMenu(store);

				System.out.print("Select item number: ");
				int edit = input.nextInt();
				input.nextLine();

				MenuItem[] menu = store.getMenu();

				if (edit >= 1 && edit <= menu.length) {

					MenuItem item = menu[edit - 1];

					System.out.print("New name: ");
					item.setName(input.nextLine());

					System.out.print("New price: ");
					item.setPrice(input.nextDouble());
					input.nextLine();

					System.out.println("Item updated!");

				} else {
					System.out.println("Invalid selection.");
				}
				break;

			case 3:
				viewMenu(store);

				MenuItem[] menuToDelete = store.getMenu();

				if (menuToDelete == null || menuToDelete.length == 0) {
					break;
				}

				System.out.print("Select item number: ");
				int delete = input.nextInt();
				input.nextLine();

				if (delete >= 1 && delete <= menuToDelete.length) {

					String itemName = menuToDelete[delete - 1].getName();

					store.removeMenuItem(itemName);

					System.out.println("Item deleted successfully!");

				} else {
					System.out.println("Invalid selection.");
				}

				break;

			case 4:

				viewMenu(store);

				System.out.print("Select item number: ");
				int selected = input.nextInt();

				System.out.print("Enter stock to add: ");
				int amount = input.nextInt();
				input.nextLine();

				MenuItem[] items = store.getMenu();

				if (selected >= 1 && selected <= items.length
				        && amount > 0) {

					items[selected - 1].addStock(amount);
					System.out.println("Stock updated!");

				} else {
					System.out.println("Invalid selection.");
				}
				break;

			case 5:
				break;

			default:
				System.out.println("Invalid choice.");
			}

			if (choice != 5) {
				System.out.println("\nPress Enter to continue...");
				input.nextLine();
			}

		} while (choice != 5);

	}

public static void viewSales(Store store) {

    clearscreen();

    System.out.println("\n========== STORE SALES ==========");
    System.out.println("Store: " + store.getName());

    System.out.println("---------------------------------");

    System.out.println("Total Orders: " + store.getTotalOrders());
    System.out.println("Total Customers: " + store.getTotalCustomers());
    System.out.println("Items Sold: " + store.getQuantitySold());

    System.out.printf("Total Revenue: PHP %.2f%n",
                      store.getTotalSales());

    System.out.println("---------------------------------");
}


// CUSTOMER GENERATION METHOD
public static void processGeneratedCustomer(Store store) {

    Customer customer = CustomerGenerator.generateCustomer();

    System.out.println("\n======================================");
    System.out.println("          NEW CUSTOMER ARRIVED!");
    System.out.println("======================================");

    System.out.println("Customer: " + customer.getName());

    Order order = CustomerGenerator.generateOrder(customer, store);

    if (order != null) {

        System.out.println("\n========== CUSTOMER ORDER ==========");

        MenuItem[] items = order.getItems();
        int[] quantities = order.getQuantities();
        
        for (int i = 0; i < order.getItemCount(); i++) {
            System.out.printf("%-20s x%-3d PHP %.2f%n",
                items[i].getName(),
                quantities[i],
                items[i].getPrice() * quantities[i]
            );
        }
        
        // Record sale
        int totalQuantity = 0;
        
        for (int i = 0; i < order.getItemCount(); i++) {
            totalQuantity += quantities[i];
        }
        
        store.recordSale(totalQuantity, order.getTotal());
                System.out.println("--------------------------------------");

        System.out.printf("Subtotal: PHP %.2f%n", order.getSubtotal());
        System.out.printf("Discount: PHP %.2f%n", order.getDiscount());
        System.out.printf("Total: PHP %.2f%n", order.getTotal());

        System.out.println("Status: " + order.getStatus());

    } else {

        System.out.println("No available items for this customer.");
    }

    System.out.println("======================================");
}

public static void startCustomerGeneration(Store store) {

    if (customerThread != null && customerThread.isAlive()) {
        return;
    }

    generatingCustomers = true;

    customerThread = new Thread(() -> {

        Random rand = new Random();

        while (generatingCustomers && store.isOpen()) {

            try {
                // Random interval: 3–8 seconds
                Thread.sleep(3000 + rand.nextInt(5000));

                if (!generatingCustomers || !store.isOpen()) {
                    break;
                }

                processGeneratedCustomer(store);

            } catch (InterruptedException e) {
                break;
            }
        }
    });

    customerThread.start();
}

public static void clearscreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
}

}
