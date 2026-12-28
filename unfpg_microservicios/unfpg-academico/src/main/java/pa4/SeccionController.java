package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/seccion")
public class SeccionController extends ResourceController {
 public SeccionController(DomainService service){super(service,"seccion");}
}
