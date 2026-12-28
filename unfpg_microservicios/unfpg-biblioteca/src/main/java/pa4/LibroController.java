package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/biblioteca/libro")
public class LibroController extends ResourceController {
 public LibroController(DomainService service){super(service,"libro");}
}
