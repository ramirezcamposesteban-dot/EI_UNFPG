package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/sexo")
public class SexoController extends ResourceController {
 public SexoController(DomainService service){super(service,"sexo");}
}
