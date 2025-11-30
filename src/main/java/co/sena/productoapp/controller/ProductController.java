package co.sena.productoapp.controller;

import co.sena.productoapp.model.Product;
import co.sena.productoapp.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC que maneja las páginas HTML (Thymeleaf).
 * Usa métodos GET y POST.
 */
@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Mostrar formulario vacío para crear un producto
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        return "form";
    }

    // Procesar formulario (POST) para crear o actualizar
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        service.save(product);
        return "redirect:/products/list";
    }

    // Lista de productos (GET)
    @GetMapping("/list")
    public String listProducts(Model model) {
        model.addAttribute("products", service.findAll());
        return "list";
    }

    // Eliminar producto (GET con parámetro)
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/products/list";
    }

    // Editar: cargar formulario con datos (GET)
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        service.findById(id).ifPresent(p -> model.addAttribute("product", p));
        return "form";
    }
}
