package models;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class DataWarehouse {
    private static ArrayList<Category> categories;
    private static ArrayList<Product> products;
    private static ArrayList<Employee> employees;
    private static ArrayList<Customer> customers;
    private static ArrayList<Order> orders;
    private static ArrayList<OrderDetail> orderDetails;

    static {
        initAllData();
    }

    private static void initAllData() {
        categories = new ArrayList<>();
        categories.add(new Category("c1", "Fruit", "Tropical fruits"));
        categories.add(new Category("c2", "Vegetables", "Fresh vegetables"));
        categories.add(new Category("c3", "Meat", "Fresh meat"));
        categories.add(new Category("c4", "Seafood", "Fresh seafood"));

        products = new ArrayList<>();
        products.add(new Product("p1", "Calamansi bag 200g", 100, 10000, 0, 0.05, categories.get(0).getCateID()));
        products.add(new Product("p2", "Seedless lime 250g", 500, 25000, 0, 0.05, categories.get(0).getCateID()));
        products.add(new Product("p3", "King orange bag 1kg", 200, 35000, 0, 0.05, categories.get(0).getCateID()));
        products.add(new Product("p4", "US Apple bag 1kg", 150, 65000, 0.1, 0.05, categories.get(0).getCateID()));
        products.add(new Product("p5", "Cavendish banana", 300, 15000, 0, 0.05, categories.get(0).getCateID()));
        products.add(new Product("p6", "Morning glory 500g", 100, 12000, 0, 0.05, categories.get(1).getCateID()));
        products.add(new Product("p7", "Bok choy 500g", 80, 15000, 0, 0.05, categories.get(1).getCateID()));
        products.add(new Product("p8", "Hydroponic lettuce 250g", 120, 20000, 0.05, 0.05, categories.get(1).getCateID()));
        products.add(new Product("p9", "VietGAP Tomato 500g", 200, 18000, 0, 0.05, categories.get(1).getCateID()));
        products.add(new Product("p10", "Potato bag 1kg", 150, 25000, 0, 0.05, categories.get(1).getCateID()));
        products.add(new Product("p11", "Pork belly 500g", 50, 85000, 0.05, 0.05, categories.get(2).getCateID()));
        products.add(new Product("p12", "Beef tenderloin 500g", 40, 150000, 0, 0.05, categories.get(2).getCateID()));
        products.add(new Product("p13", "Chicken drumstick", 100, 45000, 0, 0.05, categories.get(2).getCateID()));
        products.add(new Product("p14", "Pork spare ribs 500g", 30, 95000, 0, 0.05, categories.get(2).getCateID()));
        products.add(new Product("p15", "Egg carton 10pcs", 500, 32000, 0, 0.05, categories.get(2).getCateID()));
        products.add(new Product("p16", "Fresh tiger shrimp 500g", 20, 180000, 0.1, 0.05, categories.get(3).getCateID()));
        products.add(new Product("p17", "Ca Mau mud crab", 15, 350000, 0, 0.05, categories.get(3).getCateID()));
        products.add(new Product("p18", "Salmon Fillet 200g", 30, 120000, 0, 0.05, categories.get(3).getCateID()));
        products.add(new Product("p19", "Fresh squid 500g", 25, 140000, 0, 0.05, categories.get(3).getCateID()));
        products.add(new Product("p20", "Live clams bag 1kg", 60, 45000, 0.05, 0.05, categories.get(3).getCateID()));

        employees = new ArrayList<>();
        employees.add(new Employee("e1", "Nguyen Van A", "0901234567"));
        employees.add(new Employee("e2", "Tran Thi B", "0902345678"));
        employees.add(new Employee("e3", "Le Van C", "0903456789"));
        employees.add(new Employee("e4", "Pham Thi D", "0904567890"));
        employees.add(new Employee("e5", "Hoang Van E", "0905678901"));
        employees.add(new Employee("e6", "Ngo Thi F", "0906789012"));
        employees.add(new Employee("e7", "Vu Van G", "0907890123"));
        employees.add(new Employee("e8", "Dang Thi H", "0908901234"));
        employees.add(new Employee("e9", "Bui Van I", "0909012345"));
        employees.add(new Employee("e10", "Ly Thi J", "0901112223"));

        customers = new ArrayList<>();
        customers.add(new Customer("C001", "Yune", "02405857339958", "yune@gmail.com", "Ho Chi Minh", "15/05/1995", initDate(15, 5, 1995)));
        customers.add(new Customer("C002", "Trần Anh Tuấn", "0912345678", "tuan.ta@gmail.com", "Hà Nội", "20/10/1965", initDate(20, 10, 1965)));
        customers.add(new Customer("C003", "Lê Thị Lan", "0923456789", "lan.lt@gmail.com", "Đà Nẵng", "05/01/1975", initDate(5, 1, 1975)));
        customers.add(new Customer("C004", "Nguyễn Minh Hoàng", "0934567890", "hoang.nm@gmail.com", "Cần Thơ", "12/12/1982", initDate(12, 12, 1982)));
        customers.add(new Customer("C005", "Phạm Thanh Hà", "0945678901", "ha.pt@gmail.com", "Hải Phòng", "30/06/1990", initDate(30, 6, 1990)));
        customers.add(new Customer("C006", "Vũ Quang Huy", "0956789012", "huy.vq@gmail.com", "Huế", "18/03/1998", initDate(18, 3, 1998)));
        customers.add(new Customer("C007", "Đặng Thùy Chi", "0967890123", "chi.dt@gmail.com", "Nha Trang", "25/09/2000", initDate(25, 9, 2000)));
        customers.add(new Customer("C008", "Bùi Xuân Trường", "0978901234", "truong.bx@gmail.com", "Đà Lạt", "02/11/2005", initDate(2, 11, 2005)));
        customers.add(new Customer("C009", "Đỗ Bảo Ngọc", "0989012345", "ngoc.db@gmail.com", "Vũng Tàu", "10/07/2010", initDate(10, 7, 2010)));
        customers.add(new Customer("C010", "Lý Gia Bảo", "0901112223", "bao.lg@gmail.com", "Bắc Ninh", "14/02/2015", initDate(14, 2, 2015)));

        orders = new ArrayList<>();
        OrderStatus[] statuses = {
                OrderStatus.COMPLETED,
                OrderStatus.NOT_PAYMENT,
                OrderStatus.ON_LOGISTIC,
                OrderStatus.CUSTOMER_COMPLAIN
        };
        Random random = new Random();
        Calendar cal = Calendar.getInstance();
        cal.set(2024, 0, 1, 8, 0, 0);

        for (int i = 0; i < 100; i++) {
            Calendar orderCal = (Calendar) cal.clone();
            orderCal.add(Calendar.DAY_OF_YEAR, i * 8);
            Date orderDate = orderCal.getTime();
            String orderID = "ORD" + String.format(Locale.US, "%03d", i + 1);
            String employeeID = employees.get(i % employees.size()).getId();
            String customerID = customers.get(i % customers.size()).getCustomerID();
            OrderStatus status = statuses[random.nextInt(statuses.length)];
            orders.add(new Order(orderID, employeeID, customerID, orderDate, status));
        }

        orderDetails = new ArrayList<>();
        for (Order order : orders) {
            int numDetails = random.nextInt(10) + 1;
            ArrayList<Product> shuffledProducts = new ArrayList<>(products);
            Collections.shuffle(shuffledProducts);
            for (int i = 0; i < Math.min(numDetails, shuffledProducts.size()); i++) {
                Product p = shuffledProducts.get(i);
                int quantity = random.nextInt(10) + 1;
                double price = p.getPrice();
                double coupon = random.nextInt(11) / 100.0;
                double vat = (5 + random.nextInt(6)) / 100.0;
                orderDetails.add(new OrderDetail(order.getOrderID(), p.getProductID(), quantity, price, coupon, vat));
            }
        }
    }

    public static ArrayList<Category> getCategories() {
        return categories;
    }

    public static ArrayList<Product> getProducts() {
        return products;
    }

    public static Product downloadProduct(int i) {
        ArrayList<Product> products = getProducts();
        if(i<0 || i>=products.size())
            return null;
        return products.get(i);
    }

    public static ArrayList<Employee> getEmployees() {
        return employees;
    }

    public static ArrayList<Customer> getCustomers() {
        return customers;
    }

    public static ArrayList<Order> getOrders() {
        return orders;
    }

    public static ArrayList<OrderDetail> getOrderDetails() {
        return orderDetails;
    }

    public static double sumOfMoney(Order od) {
        double sum = 0;
        for (OrderDetail d : orderDetails) {
            if (d.getOrderID().equals(od.getOrderID())) {
                sum += d.getQuantity() * d.getPrice() * (1 - d.getCoupon()) * (1 + d.getVAT());
            }
        }
        return sum;
    }

    public static ArrayList<Order> filterOrdersByDate(Date fromDate, Date toDate) {
        ArrayList<Order> result_filter = new ArrayList<>();
        Calendar cal = Calendar.getInstance();
        cal.setTime(fromDate);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        long startTime = cal.getTimeInMillis();
        cal.setTime(toDate);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        long endTime = cal.getTimeInMillis();
        for (Order order : orders) {
            cal.setTime(order.getOrderDate());
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            long orderTime = cal.getTimeInMillis();
            if (orderTime >= startTime && orderTime <= endTime) {
                result_filter.add(order);
            }
        }
        return result_filter;
    }

    public static ArrayList<Order> filterOrdersByStatus(OrderStatus status) {
        ArrayList<Order> result_filter = new ArrayList<>();
        for (Order order : orders) {
            if (status == OrderStatus.ALL || order.getOrderStatus() == status) {
                result_filter.add(order);
            }
        }
        return result_filter;
    }

    private static Date initDate(int day, int month, int year) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day);
        return cal.getTime();
    }
}
