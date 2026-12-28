package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/aula")
public class AulaController extends ResourceController {
 public AulaController(DomainService service){super(service,"aula");}
}
