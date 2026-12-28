package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/estadomatricula")
public class EstadomatriculaController extends ResourceController {
 public EstadomatriculaController(DomainService service){super(service,"estadomatricula");}
}
