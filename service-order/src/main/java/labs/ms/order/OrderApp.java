package labs.ms.order;
import org.springframework.boot.*; import org.springframework.boot.autoconfigure.*; import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.*; import java.util.*; import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
@SpringBootApplication @EnableFeignClients
public class OrderApp { public static void main(String[] args){ SpringApplication.run(OrderApp.class, args); } }

record Product(Long id, String name){}
@RestController @RequestMapping("/orders")
class OrderController {
  private final CatalogClient catalog;
  OrderController(CatalogClient catalog){ this.catalog = catalog; }
  @GetMapping("/simulate") @CircuitBreaker(name="catalog", fallbackMethod="fallback")
  public Map<String,Object> simulate(){
    var items = catalog.products();
    return Map.of("status","created","items",items);
  }
  Map<String,Object> fallback(Throwable t){ return Map.of("status","degraded","items",List.of()); }
}
