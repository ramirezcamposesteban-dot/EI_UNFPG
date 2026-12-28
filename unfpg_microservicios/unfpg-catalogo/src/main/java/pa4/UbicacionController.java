package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/ubicacion")
public class UbicacionController extends ResourceController {
 public UbicacionController(DomainService service){super(service,"ubicacion");}
}
