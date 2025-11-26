package com.example.grpcdemo;

import io.grpc.ServerCredentials;
import io.grpc.netty.NettyServerBuilder;
import org.springframework.grpc.autoconfigure.server.GrpcServerProperties;
import org.springframework.grpc.server.NettyGrpcServerFactory;
import org.springframework.grpc.server.ServerBuilderCustomizer;

import java.util.List;

public class AltsEnabledNettyGrpcFactory extends NettyGrpcServerFactory {

    public AltsEnabledNettyGrpcFactory(GrpcServerProperties properties, List<ServerBuilderCustomizer<NettyServerBuilder>> serverBuilderCustomizers) {
        super(properties.getAddress(), serverBuilderCustomizers, null, null, null);
    }

    @Override
    protected ServerCredentials credentials() {
        return io.grpc.alts.AltsServerCredentials.create();
    }
}
