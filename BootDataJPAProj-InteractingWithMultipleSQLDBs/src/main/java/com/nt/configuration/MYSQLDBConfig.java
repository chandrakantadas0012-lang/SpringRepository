package com.nt.configuration;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;

@Configuration
public class MYSQLDBConfig {
	@Bean
	@ConfigurationProperties(prefix = "mysql.ds")
	public DataSource createMYSQLDS() {
		System.out.println("MYSQLDBConfig.createMYSQLDS()");
		return DataSourceBuilder.create().build();
	}
	@Bean(name = "mysqlEMF")
	public LocalContainerEntityManagerFactoryBean createEMFBOracle(EntityManagerFactoryBuilder builder) {
		 Map<String, Object> props=new HashMap<String, Object>();
		 props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		 props.put("hibernate.hbm2ddl.auto", "update");
		 return builder
				 .dataSource(createMYSQLDS())
				 .packages("com.nt.entity.offerentity")
				 .properties(props)
				 .build();
	}
}
