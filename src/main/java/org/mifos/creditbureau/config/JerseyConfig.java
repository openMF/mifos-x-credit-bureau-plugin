package org.mifos.creditbureau.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletProperties;
import org.springframework.context.annotation.Configuration;

//TODO swagger is returning server errors
@Configuration
public class JerseyConfig extends ResourceConfig {
    
    public JerseyConfig() {
        packages("org.mifos.creditbureau.api");
        // Let requests Jersey does not handle, such as /actuator/health, reach Spring MVC
        property(ServletProperties.FILTER_FORWARD_ON_404, true);
    }
}