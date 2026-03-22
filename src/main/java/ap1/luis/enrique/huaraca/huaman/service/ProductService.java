package ap1.luis.enrique.huaraca.huaman.service;

import ap1.luis.enrique.huaraca.huaman.model.Product;
import ap1.luis.enrique.huaraca.huaman.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public Flux<Product> findAll() {
        return repository.findAll();
    }

    public Mono<Product> findById(String id) {
        return repository.findById(id);
    }

    public Mono<Product> save(Product product) {
        return repository.save(product);
    }

    public Mono<Product> update(String id, Product product) {
        return repository.findById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setName(product.getName());
                    existingProduct.setDescription(product.getDescription());
                    existingProduct.setPrice(product.getPrice());
                    existingProduct.setStock(product.getStock());
                    existingProduct.setCategory(product.getCategory());
                    existingProduct.setBrand(product.getBrand());
                    existingProduct.setSku(product.getSku());
                    return repository.save(existingProduct);
                });
    }

    public Mono<Void> delete(String id) {
        return repository.deleteById(id);
    }
}