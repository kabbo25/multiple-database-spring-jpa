package spring.in.action.springbean;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "mySqlConnection",value = "enabled", havingValue = "true", matchIfMissing = false)
public class MySqlConnection {
    public MySqlConnection(){
        System.out.println("MySqlConnect has been established");
    }
}
