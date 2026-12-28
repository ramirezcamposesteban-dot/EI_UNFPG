package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/estadopago")
public class EstadopagoController extends ResourceController {
 public EstadopagoController(DomainService service){super(service,"estadopago");}
}
