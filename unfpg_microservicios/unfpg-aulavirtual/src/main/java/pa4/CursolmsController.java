package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/aulavirtual/cursolms")
public class CursolmsController extends ResourceController {
 public CursolmsController(DomainService service){super(service,"cursolms");}
}
