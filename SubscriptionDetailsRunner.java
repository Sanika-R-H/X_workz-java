class SubscriptionDetailsRunner {
public static void main(String[] args){

SubscriptionDetails s1 = new SubscriptionDetails();
s1.setSubscriptionId(1);
s1.setUserName("Sanika");
s1.setServiceName("Netflix");
s1.setPrice(499);
s1.setStartDate("01-01-2026");
s1.setEndDate("01-02-2026");
s1.setIsActive(true);
System.out.println(s1.getSubscriptionId());
System.out.println(s1.getUserName());
System.out.println(s1.getServiceName());
System.out.println(s1.getPrice());
System.out.println(s1.getStartDate());
System.out.println(s1.getEndDate());
System.out.println(s1.getIsActive());
System.out.println();

SubscriptionDetails s2 = new SubscriptionDetails();
s2.setSubscriptionId(2);
s2.setUserName("Ramola");
s2.setServiceName("Spotify");
s2.setPrice(119);
s2.setStartDate("05-01-2026");
s2.setEndDate("05-02-2026");
s2.setIsActive(true);
System.out.println(s2.getSubscriptionId());
System.out.println(s2.getUserName());
System.out.println(s2.getServiceName());
System.out.println(s2.getPrice());
System.out.println(s2.getStartDate());
System.out.println(s2.getEndDate());
System.out.println(s2.getIsActive());
System.out.println();

SubscriptionDetails s3 = new SubscriptionDetails();
s3.setSubscriptionId(3);
s3.setUserName("Anjali");
s3.setServiceName("Amazon Prime");
s3.setPrice(999);
s3.setStartDate("10-01-2026");
s3.setEndDate("10-01-2027");
s3.setIsActive(false);
System.out.println(s3.getSubscriptionId());
System.out.println(s3.getUserName());
System.out.println(s3.getServiceName());
System.out.println(s3.getPrice());
System.out.println(s3.getStartDate());
System.out.println(s3.getEndDate());
System.out.println(s3.getIsActive());
System.out.println();

SubscriptionDetails s4 = new SubscriptionDetails();
s4.setSubscriptionId(4);
s4.setUserName("Karthik");
s4.setServiceName("Disney+");
s4.setPrice(299);
s4.setStartDate("15-01-2026");
s4.setEndDate("15-02-2026");
s4.setIsActive(true);
System.out.println(s4.getSubscriptionId());
System.out.println(s4.getUserName());
System.out.println(s4.getServiceName());
System.out.println(s4.getPrice());
System.out.println(s4.getStartDate());
System.out.println(s4.getEndDate());
System.out.println(s4.getIsActive());
System.out.println();

SubscriptionDetails s5 = new SubscriptionDetails();
s5.setSubscriptionId(5);
s5.setUserName("Muktha");
s5.setServiceName("YouTube Premium");
s5.setPrice(129);
s5.setStartDate("20-01-2026");
s5.setEndDate("20-02-2026");
s5.setIsActive(false);
System.out.println(s5.getSubscriptionId());
System.out.println(s5.getUserName());
System.out.println(s5.getServiceName());
System.out.println(s5.getPrice());
System.out.println(s5.getStartDate());
System.out.println(s5.getEndDate());
System.out.println(s5.getIsActive());
System.out.println();

}
}