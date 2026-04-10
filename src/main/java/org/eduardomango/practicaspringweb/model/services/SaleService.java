package org.eduardomango.practicaspringweb.model.services;


import org.eduardomango.practicaspringweb.model.entities.ProductEntity;
import org.eduardomango.practicaspringweb.model.entities.SaleEntity;
import org.eduardomango.practicaspringweb.model.entities.UserEntity;
import org.eduardomango.practicaspringweb.model.exceptions.SaleNotFoundException;
import org.eduardomango.practicaspringweb.model.repositories.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleService {
    private final IRepository<SaleEntity> saleRepository;
    private ProductService productService;
    private UserService userService;

    public SaleService(IRepository<SaleEntity> saleRepository) {
        this.saleRepository = saleRepository;
    }

    // listar ventas
    public List<SaleEntity> findAll() { return saleRepository.findAll(); }

    // regsitrar venta
    public void newSale (Long productId, Long userId, Long productQuantity) {
        // validar que producto y cliente existen
        ProductEntity product = productService.findById(productId);
        UserEntity user = userService.findById(userId);

        // crear la venta
        SaleEntity sale = SaleEntity.builder()
                .id(null) // el id se generará automáticamente
                .products(product)
                .quantity(productQuantity)
                .client(user)
                .saleDate(java.time.LocalDate.now())
                .build();

        // guardar la venta
        saleRepository.save(sale);
    }

    public void deleteSale (SaleEntity sale){
        //verificacion con streams
        saleRepository.findAll()
                .stream()
                .filter(s -> s.getId() == sale.getId())
                .findFirst()
                .orElseThrow(() -> new SaleNotFoundException("Venta no encontrada"));

        saleRepository.delete(sale);
    }

    public void updateSale (SaleEntity sale){
        saleRepository.findAll()
                .stream()
                .filter(s -> s.getId() == sale.getId())
                .findFirst()
                .orElseThrow(() -> new SaleNotFoundException("Venta no encontrada"));

        saleRepository.update(sale);
    }
}
