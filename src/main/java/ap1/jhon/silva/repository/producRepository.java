package ap1.jhon.silva.repository;

import ap1.jhon.silva.model.product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface producRepository  extends ReactiveMongoRepository<product, String> {

}
