package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/conceptopago")
public class ConceptopagoController extends ResourceController {
 public ConceptopagoController(DomainService service){super(service,"conceptopago");}
}
