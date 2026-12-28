package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/matricula")
public class MatriculaController extends ResourceController {
 public MatriculaController(DomainService service){super(service,"matricula");}
}
