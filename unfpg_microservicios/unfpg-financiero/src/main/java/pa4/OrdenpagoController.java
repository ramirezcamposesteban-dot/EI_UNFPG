package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/financiero/ordenpago")
public class OrdenpagoController extends ResourceController {
 public OrdenpagoController(DomainService service){super(service,"ordenpago");}
}
