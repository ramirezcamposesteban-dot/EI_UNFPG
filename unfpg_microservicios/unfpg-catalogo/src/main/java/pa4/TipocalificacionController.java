package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/tipocalificacion")
public class TipocalificacionController extends ResourceController {
 public TipocalificacionController(DomainService service){super(service,"tipocalificacion");}
}
