package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/diasemana")
public class DiasemanaController extends ResourceController {
 public DiasemanaController(DomainService service){super(service,"diasemana");}
}
