package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/gradoinstruccion")
public class GradoinstruccionController extends ResourceController {
 public GradoinstruccionController(DomainService service){super(service,"gradoinstruccion");}
}
