package com.deekshith.journal.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="config_secrets")
@Data
@NoArgsConstructor
public class ConfigSecrets {
    private String key;
    private String value;
}
