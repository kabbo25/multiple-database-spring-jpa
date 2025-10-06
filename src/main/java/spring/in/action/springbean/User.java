//package spring.in.action.springbean;
//
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//@Component
//public class User {
//    private String name;
//    private String email;
//    @Autowired
//    private Order order;
//
//    public User() {
//        System.out.println("User create");
//    }
//
//    @PostConstruct
//    private void init() {
//        System.out.println("Order hashcode inside the User class = " + order.hashCode());
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//}
