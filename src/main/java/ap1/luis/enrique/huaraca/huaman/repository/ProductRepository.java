package ap1.luis.enrique.huaraca.huaman.repository;

import ap1.luis.enrique.huaraca.huaman.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
}