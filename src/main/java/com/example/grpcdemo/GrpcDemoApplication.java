package com.example.grpcdemo;

import io.grpc.netty.NettyServerBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.autoconfigure.server.GrpcServerFactoryCustomizer;
import org.springframework.grpc.autoconfigure.server.GrpcServerProperties;
import org.springframework.grpc.server.GrpcServerFactory;
import org.springframework.grpc.server.ServerBuilderCustomizer;

import java.util.stream.Collectors;

@SpringBootApplication
public class GrpcDemoApplication {

    private static final Logger log = LoggerFactory.getLogger(GrpcDemoApplication.class);

    static void main(String[] args) {
        SpringApplication.run(GrpcDemoApplication.class, args);
    }

    @Bean
    public GrpcServerFactory altsConfiguredServerFactory(
            GrpcServerProperties properties,
            ObjectProvider<ServerBuilderCustomizer<NettyServerBuilder>> serverBuilderCustomizersProvider,
            ObjectProvider<GrpcServerFactoryCustomizer> factoryCustomizers) {
        var customizers = serverBuilderCustomizersProvider.orderedStream().collect(Collectors.toList());
        var factory = new AltsEnabledNettyGrpcFactory(properties, customizers);
        factoryCustomizers.orderedStream().forEach(customizer -> customizer.customize(factory));
        log.info("Configured AltsEnabledNettyGrpcFactory");
        return factory;
    }

}
