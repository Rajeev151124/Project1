package com.cgsl.neura.utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Set;

import org.apache.log4j.Logger;


public class PropertiesCache {
	org.apache.log4j.Logger log=Logger.getLogger(PropertiesCache.class);
	 private final Properties configProp = new Properties();
	    
	   private PropertiesCache()
	   {
	      //Private constructor to restrict new instances
	      InputStream in = this.getClass().getClassLoader().getResourceAsStream("MailProperties.properties");
	      
	      
	      
	      try {
	          configProp.load(in);
	      } catch (IOException e) {
	          e.printStackTrace();
	          log.error(e);
	      }
	   }
	   private static class LazyHolder
	   {
	      private static final PropertiesCache INSTANCE = new PropertiesCache();
	   }
	 
	   public static PropertiesCache getInstance()
	   {
	      return LazyHolder.INSTANCE;
	   }
	    
	   public String getProperty(String key){
	      return configProp.getProperty(key);
	   }
	    
	   public Set<String> getAllPropertyNames(){
	      return configProp.stringPropertyNames();
	   }
	    
	   public boolean containsKey(String key){
	      return configProp.containsKey(key);
	   }

}
