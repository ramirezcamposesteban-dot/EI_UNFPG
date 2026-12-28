package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/persona/empleado")
public class EmpleadoController extends ResourceController {
 public EmpleadoController(DomainService service){super(service,"empleado");}
}
