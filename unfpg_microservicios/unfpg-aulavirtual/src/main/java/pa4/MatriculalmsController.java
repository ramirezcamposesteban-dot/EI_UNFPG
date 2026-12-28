package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/aulavirtual/matriculalms")
public class MatriculalmsController extends ResourceController {
 public MatriculalmsController(DomainService service){super(service,"matriculalms");}
}
