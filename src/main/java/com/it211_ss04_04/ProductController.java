package com.it211_ss04_04;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {

        products.add(
                Product.builder()
                        .productId("P001")
                        .name("Laptop")
                        .price(1500)
                        .quantity(10)
                        .build()
        );

        products.add(
                Product.builder()
                        .productId("P002")
                        .name("Mouse")
                        .price(50)
                        .quantity(30)
                        .build()
        );
    }

    // PUT: cập nhật sản phẩm
    @PutMapping("/{productId}")
    public Object updateProduct(
            @PathVariable String productId,
            @RequestBody Product product) {

        for(Product p : products){

            if(p.getProductId().equals(productId)){

                p.setName(product.getName());
                p.setPrice(product.getPrice());
                p.setQuantity(product.getQuantity());

                return p;
            }
        }

        return "Không tìm thấy sản phẩm với ID: "
                + productId;
    }

    // DELETE: xóa sản phẩm
    @DeleteMapping("/{productId}")
    public String deleteProduct(
            @PathVariable String productId){

        for(Product p : products){

            if(p.getProductId().equals(productId)){

                products.remove(p);

                return "Xóa sản phẩm "
                        + productId
                        + " thành công";
            }
        }

        return "Không tìm thấy sản phẩm với ID: "
                + productId;
    }
}