package main.ebooktreinamento.hibernate;

import java.io.Serializable;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * 
 * Arquivo de configuração do Hibernate
 * 
 */
public class HibernateUtil implements Serializable{
	
	private static final String JAVA_COMP_ENV_DATA_SOURCE = "java:/comp/env/jdbc/datasource";
	
	private static SessionFactory sessionFactory = buildSessionFactory();
	
	private static SessionFactory buildSessionFactory() {
		
		try{
			
			if(sessionFactory == null) {
				sessionFactory = new Configuration().configure().buildSessionFactory();
			}
			
			return sessionFactory;
			
		}catch(Exception e) {
			
			e.printStackTrace();
			throw new ExceptionInInitializerError("Erro ao tentar subir o banco de dados");
		}
	}
	
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
