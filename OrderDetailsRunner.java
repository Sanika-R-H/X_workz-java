class OrderDetailsRunner {
public static void main(String[] args){

OrderDetails o1 = new OrderDetails();
o1.setOrderId(101);
o1.setCustomerName("Sanika");
o1.setProductName("Laptop");
o1.setAmount(65000);
o1.setOrderDate("01-03-2026");
o1.setStatus("Shipped");
o1.setIsDelivered(false);
System.out.println(o1.getOrderId());
System.out.println(o1.getCustomerName());
System.out.println(o1.getProductName());
System.out.println(o1.getAmount());
System.out.println(o1.getOrderDate());
System.out.println(o1.getStatus());
System.out.println(o1.getIsDelivered());
System.out.println();

OrderDetails o2 = new OrderDetails();
o2.setOrderId(102);
o2.setCustomerName("Rahul");
o2.setProductName("Phone");
o2.setAmount(30000);
o2.setOrderDate("02-03-2026");
o2.setStatus("Delivered");
o2.setIsDelivered(true);
System.out.println(o2.getOrderId());
System.out.println(o2.getCustomerName());
System.out.println(o2.getProductName());
System.out.println(o2.getAmount());
System.out.println(o2.getOrderDate());
System.out.println(o2.getStatus());
System.out.println(o2.getIsDelivered());
System.out.println();


OrderDetails o3 = new OrderDetails();
o3.setOrderId(103);
o3.setCustomerName("Anu");
o3.setProductName("Shoes");
o3.setAmount(5000);
o3.setOrderDate("03-03-2026");
o3.setStatus("Processing");
o3.setIsDelivered(false);
System.out.println(o3.getOrderId());
System.out.println(o3.getCustomerName());
System.out.println(o3.getProductName());
System.out.println(o3.getAmount());
System.out.println(o3.getOrderDate());
System.out.println(o3.getStatus());
System.out.println(o3.getIsDelivered());
System.out.println();


OrderDetails o4 = new OrderDetails();
o4.setOrderId(104);
o4.setCustomerName("Kiran");
o4.setProductName("Watch");
o4.setAmount(2500);
o4.setOrderDate("04-03-2026");
o4.setStatus("Delivered");
o4.setIsDelivered(true);
System.out.println(o4.getOrderId());
System.out.println(o4.getCustomerName());
System.out.println(o4.getProductName());
System.out.println(o4.getAmount());
System.out.println(o4.getOrderDate());
System.out.println(o4.getStatus());
System.out.println(o4.getIsDelivered());
System.out.println();


OrderDetails o5 = new OrderDetails();
o5.setOrderId(105);
o5.setCustomerName("Megha");
o5.setProductName("Bag");
o5.setAmount(1200);
o5.setOrderDate("05-03-2026");
o5.setStatus("Shipped");
o5.setIsDelivered(false);
System.out.println(o5.getOrderId());
System.out.println(o5.getCustomerName());
System.out.println(o5.getProductName());
System.out.println(o5.getAmount());
System.out.println(o5.getOrderDate());
System.out.println(o5.getStatus());
System.out.println(o5.getIsDelivered());
System.out.println();


}
}