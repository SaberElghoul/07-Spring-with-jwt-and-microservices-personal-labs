package labs.ms.catalog;
import org.springframework.boot.*; import org.springframework.boot.autoconfigure.*; import org.springframework.web.bind.annotation.*;
import java.util.*;
@SpringBootApplication
public class CatalogApp { public static void main(String[] args){ SpringApplication.run(CatalogApp.class, args); } }

record Product(Long id, String name){}
@RestController @RequestMapping("/products")
class ProductController {
  @GetMapping public List<Product> all(){ return List.of(new Product(1L,"MacBook"), new Product(2L,"ThinkPad")); }
}
