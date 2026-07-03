package models;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Order implements Serializable {
    private String orderID;
    private String employeeID;
    private String customerID;
    private Date orderDate;
    private OrderStatus orderStatus;
    static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Order() {
    }

    public static SimpleDateFormat getSdf() {
        return sdf;
    }

    public static void setSdf(SimpleDateFormat sdf) {
        Order.sdf = sdf;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Order(String orderID, String employeeID, String customerID, Date orderDate, OrderStatus orderStatus) {
        this(orderID, employeeID, customerID, orderDate);
        this.orderStatus = orderStatus;
    }

    public Order(String orderID, String employeeID, String customerID, Date orderDate) {
        this.orderID = orderID;
        this.employeeID = employeeID;
        this.customerID = customerID;
        this.orderDate = orderDate;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    @Override
    public String toString() {
        String data=orderID+" \t "+sdf.format(orderDate)+DataWarehouse.sumOfMoney(this);
        return "Order{" +
                "orderID='" + orderID + '\'' +
                ", employeeID='" + employeeID + '\'' +
                ", customerID='" + customerID + '\'' +
                ", orderDate=" + orderDate +
                '}';
    }
}
