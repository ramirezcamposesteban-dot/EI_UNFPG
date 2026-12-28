package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/rollms")
public class RollmsController extends ResourceController {
 public RollmsController(DomainService service){super(service,"rollms");}
}
