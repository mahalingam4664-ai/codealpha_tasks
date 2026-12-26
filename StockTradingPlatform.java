import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {
    static class Stock {
        String symbol;
        String company;
        double price;

        Stock(String symbol, String company, double price) {
            this.symbol = symbol;
            this.company = company;
            this.price = price;
        }
    }

    static class Holding {
        Stock stock;
        int quantity;

        Holding(Stock stock, int quantity) {
            this.stock = stock;
            this.quantity = quantity;
        }
    }

    static class Transaction {
        String type;
        String symbol;
        int quantity;
        double total;

        Transaction(String type, String symbol, int quantity, double total) {
            this.type = type;
            this.symbol = symbol;
            this.quantity = quantity;
            this.total = total;
        }
    }

    static Stock findStock(ArrayList<Stock> stocks, String symbol) {
        for (Stock stock : stocks) {
            if (stock.symbol.equalsIgnoreCase(symbol)) return stock;
        }
        return null;
    }

    static Holding findHolding(ArrayList<Holding> holdings, String symbol) {
        for (Holding holding : holdings) {
            if (holding.stock.symbol.equalsIgnoreCase(symbol)) return holding;
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Stock> stocks = new ArrayList<>();
        ArrayList<Holding> portfolio = new ArrayList<>();
        ArrayList<Transaction> history = new ArrayList<>();

        // Fictional sample market data for learning purposes.
        stocks.add(new Stock("TCS", "Tata Consultancy Services", 3500.00));
        stocks.add(new Stock("INFY", "Infosys", 1500.00));
        stocks.add(new Stock("WIPRO", "Wipro", 500.00));
        stocks.add(new Stock("HDFC", "HDFC Bank", 1600.00));

        double cash = 100000.00;
        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM (SIMULATION) =====");
            System.out.println("1. View market");
            System.out.println("2. Buy stocks");
            System.out.println("3. Sell stocks");
            System.out.println("4. View portfolio");
            System.out.println("5. View transaction history");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nSymbol  Company                         Price (Rs.)");
                    for (Stock stock : stocks) {
                        System.out.printf("%-7s %-32s %.2f%n",
                                stock.symbol, stock.company, stock.price);
                    }
                    break;

                case 2: {
                    System.out.print("Enter stock symbol to buy: ");
                    String symbol = sc.next().toUpperCase();
                    Stock stock = findStock(stocks, symbol);
                    if (stock == null) {
                        System.out.println("Stock not found.");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    double total = stock.price * quantity;

                    if (quantity <= 0) {
                        System.out.println("Quantity must be positive.");
                    } else if (total > cash) {
                        System.out.println("Insufficient virtual cash.");
                    } else {
                        cash -= total;
                        Holding holding = findHolding(portfolio, symbol);
                        if (holding == null) portfolio.add(new Holding(stock, quantity));
                        else holding.quantity += quantity;
                        history.add(new Transaction("BUY", symbol, quantity, total));
                        System.out.printf("Purchase successful. Amount: Rs. %.2f%n", total);
                    }
                    break;
                }

                case 3: {
                    System.out.print("Enter stock symbol to sell: ");
                    String symbol = sc.next().toUpperCase();
                    Holding holding = findHolding(portfolio, symbol);
                    if (holding == null) {
                        System.out.println("You do not own this stock.");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity <= 0 || quantity > holding.quantity) {
                        System.out.println("Invalid quantity. Available: " + holding.quantity);
                    } else {
                        double total = holding.stock.price * quantity;
                        cash += total;
                        holding.quantity -= quantity;
                        history.add(new Transaction("SELL", symbol, quantity, total));
                        if (holding.quantity == 0) portfolio.remove(holding);
                        System.out.printf("Sale successful. Amount received: Rs. %.2f%n", total);
                    }
                    break;
                }

                case 4:
                    System.out.println("\n========== YOUR PORTFOLIO ==========");
                    System.out.printf("Available virtual cash: Rs. %.2f%n", cash);
                    double portfolioValue = 0;
                    if (portfolio.isEmpty()) System.out.println("No stocks in portfolio.");
                    for (Holding holding : portfolio) {
                        double value = holding.quantity * holding.stock.price;
                        portfolioValue += value;
                        System.out.printf("%-7s Quantity: %-5d Current value: Rs. %.2f%n",
                                holding.stock.symbol, holding.quantity, value);
                    }
                    System.out.printf("Total stock value: Rs. %.2f%n", portfolioValue);
                    System.out.printf("Total account value: Rs. %.2f%n", cash + portfolioValue);
                    break;

                case 5:
                    System.out.println("\n========== TRANSACTION HISTORY ==========");
                    if (history.isEmpty()) System.out.println("No transactions yet.");
                    for (Transaction transaction : history) {
                        System.out.printf("%s %d shares of %s - Rs. %.2f%n",
                                transaction.type, transaction.quantity,
                                transaction.symbol, transaction.total);
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using the simulation.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}

