package spring.in.action.springbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
@Component
@RestController
public class Controller {
    @Autowired
    private Order order;



    @GetMapping("/hello")
    public String hello(){
        order.process();
        return "hello world";
    }
}
