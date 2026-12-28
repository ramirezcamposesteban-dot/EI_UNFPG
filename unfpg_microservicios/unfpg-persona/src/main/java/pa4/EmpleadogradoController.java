package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/persona/empleadogrado")
public class EmpleadogradoController extends ResourceController {
 public EmpleadogradoController(DomainService service){super(service,"empleadogrado");}
}
