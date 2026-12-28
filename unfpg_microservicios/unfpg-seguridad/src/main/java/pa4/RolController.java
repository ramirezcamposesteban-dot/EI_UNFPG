package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/seguridad/rol")
public class RolController extends ResourceController {
 public RolController(DomainService service){super(service,"rol");}
}
