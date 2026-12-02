package com.louaraya.ms_productos.config;

import com.louaraya.ms_productos.model.Producto;
import com.louaraya.ms_productos.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    public DataLoader(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(String... args) {
        if (productoRepository.count() == 0) {
            productoRepository.saveAll(List.of(
                    new Producto(
                            null,
                            "Arco de Macramé",
                            "Matrimonios",
                            "Arco artesanal para ceremonias.",
                            "Algodón y madera",
                            "200 x 180 cm",
                            120000,
                            true
                    ),
                    new Producto(
                            null,
                            "Colgante Festival",
                            "Festivales",
                            "Decoración artesanal para eventos.",
                            "Cordón de algodón",
                            "80 x 50 cm",
                            45000,
                            true
                    ),
                    new Producto(
                            null,
                            "Tapiz Bohemio",
                            "Interiores",
                            "Tapiz para decoración del hogar.",
                            "Algodón natural",
                            "120 x 80 cm",
                            65000,
                            false
                    )
            ));
        }
    }
}