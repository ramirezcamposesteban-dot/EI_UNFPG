package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/academico/planestudio")
public class PlanestudioController extends ResourceController {
 public PlanestudioController(DomainService service){super(service,"planestudio");}
}
