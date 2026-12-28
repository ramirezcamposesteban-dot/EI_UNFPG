package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/bloque")
public class BloqueController extends ResourceController {
 public BloqueController(DomainService service){super(service,"bloque");}
}
