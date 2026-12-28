package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/programa")
public class ProgramaController extends ResourceController {
 public ProgramaController(DomainService service){super(service,"programa");}
}
