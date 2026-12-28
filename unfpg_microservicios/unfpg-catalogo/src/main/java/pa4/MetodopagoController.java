package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/metodopago")
public class MetodopagoController extends ResourceController {
 public MetodopagoController(DomainService service){super(service,"metodopago");}
}
