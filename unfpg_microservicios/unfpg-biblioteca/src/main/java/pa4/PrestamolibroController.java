package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/biblioteca/prestamolibro")
public class PrestamolibroController extends ResourceController {
 public PrestamolibroController(DomainService service){super(service,"prestamolibro");}
}
