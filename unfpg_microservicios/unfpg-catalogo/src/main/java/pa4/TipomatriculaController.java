package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/tipomatricula")
public class TipomatriculaController extends ResourceController {
 public TipomatriculaController(DomainService service){super(service,"tipomatricula");}
}
