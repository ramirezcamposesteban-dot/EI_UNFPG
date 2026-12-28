package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/persona/alumno")
public class AlumnoController extends ResourceController {
 public AlumnoController(DomainService service){super(service,"alumno");}
}
