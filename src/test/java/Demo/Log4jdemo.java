package Demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;



public class Log4jdemo {



	public static void main(String[] args) {
		Logger log = (Logger) LogManager.getLogger(Log4jdemo.class);

		System.out.println("\n Hello world   \n");

		log.info("this msg is info msg");
		log.error("this is error msg");
		log.warn("this is warn msg");
		
		System.out.println("\n completed");
	}

}
