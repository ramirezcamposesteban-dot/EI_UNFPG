package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/seguridad/usuariorol")
public class UsuariorolController extends ResourceController {
 public UsuariorolController(DomainService service){super(service,"usuariorol");}
}
