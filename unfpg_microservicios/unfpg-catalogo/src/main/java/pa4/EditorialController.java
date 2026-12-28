package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/editorial")
public class EditorialController extends ResourceController {
 public EditorialController(DomainService service){super(service,"editorial");}
}
