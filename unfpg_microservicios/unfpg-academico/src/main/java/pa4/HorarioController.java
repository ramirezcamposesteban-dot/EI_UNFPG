package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/horario")
public class HorarioController extends ResourceController {
 public HorarioController(DomainService service){super(service,"horario");}
}
