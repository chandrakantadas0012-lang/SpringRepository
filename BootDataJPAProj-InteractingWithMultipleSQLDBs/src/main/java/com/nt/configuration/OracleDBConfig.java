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
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;

import jakarta.persistence.EntityManagerFactory;

@Configuration
public class OracleDBConfig {
	private final DataSource createMySQLDS;
	OracleDBConfig(DataSource createMySQLDS){
		this.createMySQLDS=createMySQLDS ; 
	}
	@Bean(name = "oraDS")
	@ConfigurationProperties(prefix = "ora.ds")
	@Primary
	public DataSource createOracleDS() {
		System.out.println("OracleDBConfig.createOracleDS()");
		return DataSourceBuilder.create().build();
	}
	
	@Bean(name = "oraEMF")
	@Primary
	public LocalContainerEntityManagerFactoryBean createEMFBOracle(EntityManagerFactoryBuilder builder) {
		 Map<String, Object> props=new HashMap<String, Object>();
		 props.put("hibernate.dialect", "org.hibernate.dialect.OracleDialect");
		 props.put("hibernate.hbm2ddl.auto", "update");
		 return builder
				 .dataSource(createOracleDS())
				 .packages("com.nt.entity.prodentity")
				 .properties(props)
				 .build();
	}
	
	public JpaTransactionManager createTxMgmtForOracle(EntityManagerFactory factory) {
		return null;
		
	}
}
