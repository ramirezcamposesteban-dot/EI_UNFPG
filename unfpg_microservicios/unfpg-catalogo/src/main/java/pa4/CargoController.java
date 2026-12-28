package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/cargo")
public class CargoController extends ResourceController {
 public CargoController(DomainService service){super(service,"cargo");}
}
