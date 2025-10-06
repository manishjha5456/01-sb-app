package co.manish.boot.beans.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.manish.boot.utils.SecurityUtility;

@Configuration
public class TicketConfiguration {

	public TicketConfiguration() {
		System.out.println("TicketConfiguration :: Constructor");
	}
	@Bean
	public SecurityUtility getSecurityUtility() {
		return new SecurityUtility();
	}
}
