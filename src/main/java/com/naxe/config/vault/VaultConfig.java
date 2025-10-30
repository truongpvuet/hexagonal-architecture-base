//package com.naxe.config.vault;
//
//import com.naxe.application.third_party.vault.service.VaultConnector;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.vault.authentication.ClientAuthentication;
//import org.springframework.vault.authentication.TokenAuthentication;
//import org.springframework.vault.client.VaultEndpoint;
//import org.springframework.vault.config.AbstractVaultConfiguration;
//
//@Configuration
//public class VaultConfig extends AbstractVaultConfiguration {
//
//    @Autowired
//    private VaultConnector vaultConnector;
//
//    @Value("${vault.host}")
//    private String host;
//
//    @Value("${vault.port}")
//    private int port;
//
//    @Override
//    public VaultEndpoint vaultEndpoint() {
//        return VaultEndpoint.create(host, port);
//    }
//
//    @Override
//    public ClientAuthentication clientAuthentication() {
//        return new TokenAuthentication(vaultConnector.getToken());
//    }
//}