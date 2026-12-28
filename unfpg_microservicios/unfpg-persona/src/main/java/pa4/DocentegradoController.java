package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/persona/docentegrado")
public class DocentegradoController extends ResourceController {
 public DocentegradoController(DomainService service){super(service,"docentegrado");}
}
