package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/detallematricula")
public class DetallematriculaController extends ResourceController {
 public DetallematriculaController(DomainService service){super(service,"detallematricula");}
}
