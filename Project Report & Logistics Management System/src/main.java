// ===== DECORATOR PATTERN (REPORT SYSTEM) =====

interface IReport {
    String generate();
}

// Base reports
class SalesReport implements IReport {

    public String generate() {
        return "Sales Report:\n" +
                "2024-01-01 | Order1 | $100\n" +
                "2024-01-02 | Order2 | $200\n";
    }
}

class UserReport implements IReport {

    public String generate() {
        return "User Report:\n" +
                "User1 | Premium\n" +
                "User2 | Standard\n";
    }
}

// Base decorator
abstract class ReportDecorator implements IReport {

    protected IReport report;

    public ReportDecorator(IReport report) {
        this.report = report;
    }

    public String generate() {
        return report.generate();
    }
}

// Date filter
class DateFilterDecorator extends ReportDecorator {

    public DateFilterDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\n[Filtered by Date]";
    }
}

// Sorting
class SortingDecorator extends ReportDecorator {

    public SortingDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\n[Sorted Data]";
    }
}

// CSV export
class CsvExportDecorator extends ReportDecorator {

    public CsvExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\n[Exported to CSV]";
    }
}

// PDF export
class PdfExportDecorator extends ReportDecorator {

    public PdfExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\n[Exported to PDF]";
    }
}

// Additional decorator
class SalesAmountFilterDecorator extends ReportDecorator {

    public SalesAmountFilterDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + "\n[Filtered by Sales Amount]";
    }
}



// ===== ADAPTER PATTERN (LOGISTICS SYSTEM) =====

// Internal interface
interface IInternalDeliveryService {

    void deliverOrder(String orderId);

    String getDeliveryStatus(String orderId);

    double calculateCost(double weight);
}

// Internal delivery
class InternalDeliveryService implements IInternalDeliveryService {

    public void deliverOrder(String orderId) {
        System.out.println("Internal delivery started for order: " + orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return "Internal delivery in progress for order: " + orderId;
    }

    public double calculateCost(double weight) {
        return weight * 2;
    }
}



// ===== External service A =====

class ExternalLogisticsServiceA {

    public void shipItem(int itemId) {
        System.out.println("ServiceA shipping item: " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "ServiceA tracking shipment: " + shipmentId;
    }

    public double price(double weight) {
        return weight * 3;
    }
}

// Adapter A
class LogisticsAdapterA implements IInternalDeliveryService {

    private ExternalLogisticsServiceA service = new ExternalLogisticsServiceA();

    public void deliverOrder(String orderId) {
        try {
            int id = Integer.parseInt(orderId);
            service.shipItem(id);
        } catch (Exception e) {
            System.out.println("Error delivering order via ServiceA");
        }
    }

    public String getDeliveryStatus(String orderId) {
        return service.trackShipment(Integer.parseInt(orderId));
    }

    public double calculateCost(double weight) {
        return service.price(weight);
    }
}



// ===== External service B =====

class ExternalLogisticsServiceB {

    public void sendPackage(String packageInfo) {
        System.out.println("ServiceB sending package: " + packageInfo);
    }

    public String checkPackageStatus(String code) {
        return "ServiceB package status: " + code;
    }

    public double deliveryPrice(double weight) {
        return weight * 4;
    }
}

// Adapter B
class LogisticsAdapterB implements IInternalDeliveryService {

    private ExternalLogisticsServiceB service = new ExternalLogisticsServiceB();

    public void deliverOrder(String orderId) {
        service.sendPackage(orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return service.checkPackageStatus(orderId);
    }

    public double calculateCost(double weight) {
        return service.deliveryPrice(weight);
    }
}



// ===== Additional external service C =====

class ExternalLogisticsServiceC {

    public void startDelivery(String order) {
        System.out.println("ServiceC delivering: " + order);
    }

    public String getStatus(String order) {
        return "ServiceC status: Delivered";
    }

    public double cost(double weight) {
        return weight * 5;
    }
}

// Adapter C
class LogisticsAdapterC implements IInternalDeliveryService {

    private ExternalLogisticsServiceC service = new ExternalLogisticsServiceC();

    public void deliverOrder(String orderId) {
        service.startDelivery(orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return service.getStatus(orderId);
    }

    public double calculateCost(double weight) {
        return service.cost(weight);
    }
}



// ===== Factory =====

class DeliveryServiceFactory {

    public static IInternalDeliveryService getService(String type) {

        switch (type) {

            case "internal":
                return new InternalDeliveryService();

            case "A":
                return new LogisticsAdapterA();

            case "B":
                return new LogisticsAdapterB();

            case "C":
                return new LogisticsAdapterC();

            default:
                throw new IllegalArgumentException("Unknown service type");
        }
    }
}



// ===== MAIN (CLIENT CODE) =====

public class Main {

    public static void main(String[] args) {

        System.out.println("===== REPORT SYSTEM =====");

        IReport report = new SalesReport();

        report = new DateFilterDecorator(report);
        report = new SortingDecorator(report);
        report = new CsvExportDecorator(report);

        System.out.println(report.generate());


        System.out.println("\n===== USER REPORT =====");

        IReport userReport = new UserReport();

        userReport = new SalesAmountFilterDecorator(userReport);
        userReport = new PdfExportDecorator(userReport);

        System.out.println(userReport.generate());



        System.out.println("\n===== DELIVERY SYSTEM =====");

        IInternalDeliveryService delivery =
                DeliveryServiceFactory.getService("A");

        delivery.deliverOrder("101");
        System.out.println(delivery.getDeliveryStatus("101"));
        System.out.println("Cost: " + delivery.calculateCost(10));


        System.out.println("\n--- Using Service B ---");

        delivery = DeliveryServiceFactory.getService("B");

        delivery.deliverOrder("ORDER-B");
        System.out.println(delivery.getDeliveryStatus("ORDER-B"));
        System.out.println("Cost: " + delivery.calculateCost(10));


        System.out.println("\n--- Using Service C ---");

        delivery = DeliveryServiceFactory.getService("C");

        delivery.deliverOrder("ORDER-C");
        System.out.println(delivery.getDeliveryStatus("ORDER-C"));
        System.out.println("Cost: " + delivery.calculateCost(10));
    }
}