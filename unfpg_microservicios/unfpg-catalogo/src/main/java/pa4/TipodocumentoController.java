package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/catalogo/tipodocumento")
public class TipodocumentoController extends ResourceController {
 public TipodocumentoController(DomainService service){super(service,"tipodocumento");}
}
