//package com.naxe.config;//package com.naxe.Application.config;
//
//import com.naxe.application.service.BaseService;
//import jakarta.annotation.PostConstruct;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.util.ObjectUtils;
//import org.springframework.vault.core.VaultOperations;
//import org.springframework.vault.support.VaultResponseSupport;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Configuration
//@Slf4j
//public class VaultSecretConfig extends BaseService {
//
//    @Value("${vault.secret.path}")
//    private String vaultSecretPath;
//
//    @Autowired
//    private VaultOperations vaultOperations;
//
//    private Map<String, String> MAP_DATA = new HashMap<>();
//
//    public String getData(String key) {
//        if (ObjectUtils.isEmpty(MAP_DATA)) {
//            return null;
//        }
//        return MAP_DATA.getOrDefault(key, null);
//    }
//
//    @PostConstruct
//    public void initVault() {
//        try {
//            log.info("[initVault]__Load data from vault START >>> ");
//            VaultResponseSupport<Map> vaultResponse = vaultOperations.read(this.vaultSecretPath, Map.class);
//            HashMap<String, Map> secretMap = (HashMap) vaultResponse.getData();
//            MAP_DATA = secretMap.get("data");
//        } catch (Exception ex) {
//            log.error("[initVault]__Load data from vault", ex);
//        }
//        log.info("[initVault]__Load data from vault - Size of map: {} ", MAP_DATA.size());
//    }
//}