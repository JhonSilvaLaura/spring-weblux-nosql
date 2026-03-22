package ap1.jhon.silva.service.Impl;


import ap1.jhon.silva.model.product;
import ap1.jhon.silva.repository.producRepository;
import ap1.jhon.silva.service.IProducto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
@AllArgsConstructor
@NoArgsConstructor
public class ImplProduct  implements IProducto {

    @Autowired
    private producRepository repo;


    @Override
    public Flux<product> findAll() {
        return repo.findAll();
    }

    @Override
    public Mono<product> findById(String id) {
        return repo.findById(id);
    }

    @Override
    public Mono<product> save(product product) {
        product.setActivo(true);
        return repo.save(product);
    }

    @Override
    public Mono<product> update(product product) {
        product.setActivo(true);
        return repo.save(product);
    }

    @Override
    public Mono<product> eliminarLogicamente(String id) {

        return repo.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .flatMap(producto -> {
                    producto.setActivo(false);
                    return repo.save(producto);
                });
    }
}
