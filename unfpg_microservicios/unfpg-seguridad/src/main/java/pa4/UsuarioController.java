package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/seguridad/usuario")
public class UsuarioController extends ResourceController {
 public UsuarioController(DomainService service){super(service,"usuario");}
}
