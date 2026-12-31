package com.deekshith.journal.cache;

import com.deekshith.journal.entity.ConfigSecrets;
import com.deekshith.journal.respository.ConfigSecretsRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {
    @Autowired
    private ConfigSecretsRepository configSecretsRepository;

    public Map<String, String> secrets;

    @PostConstruct
    public void loadSecrets() {
        secrets = new HashMap<>();
        List<ConfigSecrets> all = configSecretsRepository.findAll();
        for (ConfigSecrets secret : all) {
            secrets.put(secret.getKey(), secret.getValue());
        }
    }

}
