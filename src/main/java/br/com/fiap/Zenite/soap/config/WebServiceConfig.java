package br.com.fiap.Zenite.soap.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;

import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;

@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet>
    messageDispatcherServlet(
            ApplicationContext context) {

        MessageDispatcherServlet servlet =
                new MessageDispatcherServlet();

        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);

        return new ServletRegistrationBean<>(
                servlet,
                "/ws/*");
    }

    @Bean(name = "emissoes")
    public DefaultWsdl11Definition defaultWsdl11Definition(
            XsdSchema emissoesSchema) {

        DefaultWsdl11Definition wsdl =
                new DefaultWsdl11Definition();

        wsdl.setPortTypeName("EmissoesPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace(
                "http://fiap.com/zenite/emissoes");

        wsdl.setSchema(emissoesSchema);

        return wsdl;
    }

    @Bean
    public XsdSchema emissoesSchema() {

        return new SimpleXsdSchema(
                new ClassPathResource(
                        "emissoes.xsd"));
    }
}