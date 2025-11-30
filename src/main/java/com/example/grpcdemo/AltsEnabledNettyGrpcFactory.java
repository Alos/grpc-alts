package com.example.grpcdemo;

import io.grpc.ServerCredentials;
import io.grpc.TlsServerCredentials;
import io.grpc.netty.NettyServerBuilder;
import org.springframework.grpc.autoconfigure.server.GrpcServerProperties;
import org.springframework.grpc.server.NettyGrpcServerFactory;
import org.springframework.grpc.server.ServerBuilderCustomizer;
import org.springframework.lang.Nullable;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;
import java.util.List;

public class AltsEnabledNettyGrpcFactory extends NettyGrpcServerFactory {

    public AltsEnabledNettyGrpcFactory(GrpcServerProperties properties, List<ServerBuilderCustomizer<NettyServerBuilder>> serverBuilderCustomizers, @Nullable KeyManagerFactory keyManager, @Nullable TrustManagerFactory trustManager,
                                       @Nullable TlsServerCredentials.ClientAuth clientAuth) {
        super(properties.getAddress(), serverBuilderCustomizers, keyManager, trustManager, clientAuth);
    }

    @Override
    protected ServerCredentials credentials() {
        return io.grpc.alts.AltsServerCredentials.newBuilder().enableUntrustedAltsForTesting().build();
    }
}
