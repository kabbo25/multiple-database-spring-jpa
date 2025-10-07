package spring.in.action.springbean;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class DbConnection {
    @Autowired(required = false)
    private MySqlConnection mySqlConnection;
    @Autowired(required = false)
    private NoSqlConnection noSqlConnection;

    @PostConstruct
    public void init(){
        System.out.println("DB connection has been established with below dependency");
        System.out.println("is MySql connect is null "+ Objects.isNull(mySqlConnection));
        System.out.println("is noSql connect is null "+ Objects.isNull(noSqlConnection));
    }
}
