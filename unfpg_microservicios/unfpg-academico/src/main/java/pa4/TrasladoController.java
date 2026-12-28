package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/traslado")
public class TrasladoController extends ResourceController {
 public TrasladoController(DomainService service){super(service,"traslado");}
}
