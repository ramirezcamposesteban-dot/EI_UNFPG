package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/tipoaula")
public class TipoaulaController extends ResourceController {
 public TipoaulaController(DomainService service){super(service,"tipoaula");}
}
