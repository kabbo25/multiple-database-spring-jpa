package spring.in.action.springbean;

import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(
        basePackages = "spring.in.action.springbean.repository",
        entityManagerFactoryRef = "localMySqlEntityManagerFactoryBean",
        transactionManagerRef = "mySqlTransactionManager"

)
public class MySqlEntityManager {
    @Bean
    LocalContainerEntityManagerFactoryBean localMySqlEntityManagerFactoryBean(DataSource dataSource, EntityManagerFactoryBuilder builder){
        return builder
                .dataSource(dataSource)
                .packages("spring.in.action.springbean.entity")
                .build();

    }
    @Bean
    public PlatformTransactionManager mySqlTransactionManager(LocalContainerEntityManagerFactoryBean  localMySqlEntityManagerFactoryBean){
        assert localMySqlEntityManagerFactoryBean.getObject() != null;
        return new JpaTransactionManager(localMySqlEntityManagerFactoryBean.getObject());
    }

}


