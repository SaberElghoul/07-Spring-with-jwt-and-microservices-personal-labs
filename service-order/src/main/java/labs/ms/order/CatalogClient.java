package labs.ms.order;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
@FeignClient(name="service-catalog")
public interface CatalogClient {
  @GetMapping("/products")
  List<Product> products();
}
record Product(Long id, String name){}
