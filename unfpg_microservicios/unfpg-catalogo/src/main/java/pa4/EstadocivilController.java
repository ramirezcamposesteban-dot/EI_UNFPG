package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/estadocivil")
public class EstadocivilController extends ResourceController {
 public EstadocivilController(DomainService service){super(service,"estadocivil");}
}
