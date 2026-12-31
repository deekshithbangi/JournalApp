package com.deekshith.journal.respository;

import com.deekshith.journal.entity.ConfigSecrets;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigSecretsRepository extends MongoRepository<ConfigSecrets, ObjectId> {

}
