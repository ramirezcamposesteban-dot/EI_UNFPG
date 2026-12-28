package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/categorialibro")
public class CategorialibroController extends ResourceController {
 public CategorialibroController(DomainService service){super(service,"categorialibro");}
}
