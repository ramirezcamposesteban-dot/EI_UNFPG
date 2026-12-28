package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/asistencia")
public class AsistenciaController extends ResourceController {
 public AsistenciaController(DomainService service){super(service,"asistencia");}
}
