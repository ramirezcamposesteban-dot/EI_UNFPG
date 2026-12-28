package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/biblioteca/ejemplarlibro")
public class EjemplarlibroController extends ResourceController {
 public EjemplarlibroController(DomainService service){super(service,"ejemplarlibro");}
}
