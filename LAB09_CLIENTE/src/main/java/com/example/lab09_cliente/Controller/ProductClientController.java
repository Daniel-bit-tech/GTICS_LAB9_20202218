package com.example.lab09_cliente.Controller;
import com.example.lab09_cliente.DTOS.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;


@Controller
public class ProductClientController {

    @Autowired
    RestTemplate restTemplate;
    private final String API_URL = "http://localhost:8080/api/product";


    @GetMapping(value = {"/", "/product/list"})
    public String listAndSearchProducts(@RequestParam(name = "id", required = false) String id,
                                        Model model) {

        // Listar prdocuto
        try {
            ResponseEntity<ProductDto[]> responseList =
                    restTemplate.getForEntity(API_URL, ProductDto[].class);

            model.addAttribute("products", Arrays.asList(responseList.getBody()));

        } catch (HttpClientErrorException e) {
            model.addAttribute("errorList", "Error " + e.getMessage());
        }

        // buscar producto
        if (id != null && !id.trim().isEmpty()) {
            try {
                ResponseEntity<ProductDto> responseSearch =
                        restTemplate.getForEntity(API_URL + "/" + id, ProductDto.class);

                model.addAttribute("productFound", responseSearch.getBody());

            } catch (HttpClientErrorException.NotFound e) {
                model.addAttribute("errorSearch", "Producto no encontrado.");
            } catch (HttpClientErrorException e) {
                model.addAttribute("errorSearch", "Error" + e.getMessage());
            }
        }

        return "index";
    }
}
