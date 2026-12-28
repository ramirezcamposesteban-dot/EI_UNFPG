package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/estadoprestamolibro")
public class EstadoprestamolibroController extends ResourceController {
 public EstadoprestamolibroController(DomainService service){super(service,"estadoprestamolibro");}
}
