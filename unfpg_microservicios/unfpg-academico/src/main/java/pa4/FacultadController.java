package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/facultad")
public class FacultadController extends ResourceController {
 public FacultadController(DomainService service){super(service,"facultad");}
}
