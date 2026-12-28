package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/estadoaula")
public class EstadoaulaController extends ResourceController {
 public EstadoaulaController(DomainService service){super(service,"estadoaula");}
}
