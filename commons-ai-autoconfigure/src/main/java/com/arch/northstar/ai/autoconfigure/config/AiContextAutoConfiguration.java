package com.arch.northstar.ai.autoconfigure.config;

import com.arch.northstar.ai.autoconfigure.filter.AiExecutionContextFilter;
import com.arch.northstar.ai.autoconfigure.properties.AiContextProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

@AutoConfiguration
@EnableConfigurationProperties(AiContextProperties.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnProperty(
        prefix = "platform.ai.context",
        name = "enabled",
        havingValue = "true"
)
public class AiContextAutoConfiguration {

    @Bean
    public FilterRegistrationBean<AiExecutionContextFilter> aiContextFilter(
            AiContextProperties props) {

        FilterRegistrationBean<AiExecutionContextFilter> bean =
                new FilterRegistrationBean<>();

        bean.setFilter(new AiExecutionContextFilter(props));
        bean.setOrder(Ordered.HIGHEST_PRECEDENCE + 10);
        return bean;
    }
}
