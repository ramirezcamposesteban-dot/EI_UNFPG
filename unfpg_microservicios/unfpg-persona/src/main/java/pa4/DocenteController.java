package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/persona/docente")
public class DocenteController extends ResourceController {
 public DocenteController(DomainService service){super(service,"docente");}
}
