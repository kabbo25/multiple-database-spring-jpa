package spring.in.action.springbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class Order {


    public Order() {
        System.out.println("📦 Order constructor");
        System.out.println("   Order hashcode: " + this.hashCode());
    }

    public void process(){
        System.out.println("📦 Order.process() called");
        System.out.println("   Request ID from Order: " + this.hashCode());
    }
}
