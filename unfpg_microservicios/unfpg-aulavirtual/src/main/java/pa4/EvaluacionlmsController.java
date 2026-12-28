package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/aulavirtual/evaluacionlms")
public class EvaluacionlmsController extends ResourceController {
 public EvaluacionlmsController(DomainService service){super(service,"evaluacionlms");}
}
