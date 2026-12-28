package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/curso")
public class CursoController extends ResourceController {
 public CursoController(DomainService service){super(service,"curso");}
}
