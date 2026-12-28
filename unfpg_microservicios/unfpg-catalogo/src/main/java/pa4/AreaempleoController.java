package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/areaempleo")
public class AreaempleoController extends ResourceController {
 public AreaempleoController(DomainService service){super(service,"areaempleo");}
}
