package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/calificacion")
public class CalificacionController extends ResourceController {
 public CalificacionController(DomainService service){super(service,"calificacion");}
}
