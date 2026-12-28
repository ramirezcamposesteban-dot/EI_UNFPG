package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/distrito")
public class DistritoController extends ResourceController {
 public DistritoController(DomainService service){super(service,"distrito");}
}
