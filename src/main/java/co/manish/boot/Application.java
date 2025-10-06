package co.manish.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import co.manish.boot.beans.Car;

//@SpringBootApplication
@ComponentScan
//@SpringBootConfiguration
//@EnableAutoConfiguration
public class Application {
	public static void main(String[] args) {
		 ApplicationContext context=SpringApplication.run(Application.class, args);
		 System.out.println("-".repeat(100));
		 System.out.println("number of beans are = "+context.getBeanDefinitionCount());
//		 String[] beans=context.getBeanDefinitionNames();
//		 Arrays.stream(beans).forEach(bn -> System.out.println(bn));
//		 Car car=new Car();
//		 Car car=context.getBean(Car.class);
		 Car car=(Car) context.getBean("car");
		 car.startJourney();
	}

}
