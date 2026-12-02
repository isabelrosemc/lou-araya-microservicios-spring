package com.louaraya.ms_productos.service;

import com.louaraya.ms_productos.model.Producto;
import com.louaraya.ms_productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> buscarPorId(Integer id) {
        return productoRepository.findById(id);
    }

    public Producto crear(Producto producto) {
        producto.setId(null);
        if (producto.getDisponible() == null) {
            producto.setDisponible(true);
        }
        return productoRepository.save(producto);
    }

    public Optional<Producto> actualizar(Integer id, Producto datos) {
        return productoRepository.findById(id).map(existente -> {
            existente.setNombre(datos.getNombre());
            existente.setCategoria(datos.getCategoria());
            existente.setDescripcion(datos.getDescripcion());
            existente.setMaterial(datos.getMaterial());
            existente.setDimensiones(datos.getDimensiones());
            existente.setPrecio(datos.getPrecio());
            existente.setDisponible(
                    datos.getDisponible() != null ? datos.getDisponible() : existente.getDisponible()
            );
            return productoRepository.save(existente);
        });
    }

    public boolean eliminar(Integer id) {
        if (!productoRepository.existsById(id)) {
            return false;
        }
        productoRepository.deleteById(id);
        return true;
    }
}