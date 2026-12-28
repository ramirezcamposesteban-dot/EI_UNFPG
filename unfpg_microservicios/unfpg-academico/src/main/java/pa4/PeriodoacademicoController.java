package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/periodoacademico")
public class PeriodoacademicoController extends ResourceController {
 public PeriodoacademicoController(DomainService service){super(service,"periodoacademico");}
}
