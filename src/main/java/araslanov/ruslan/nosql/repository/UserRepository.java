package araslanov.ruslan.nosql.repository;

import araslanov.ruslan.nosql.entites.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository  extends MongoRepository<User, String> {
    List<User> findByName(String name);

    Optional<User> findByEmail(String email);

    List<User> findByAgeGreaterThan(Integer age);

    boolean existsByEmail(String email);

}
