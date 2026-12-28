package pa4;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/financiero/pago")
public class PagoController extends ResourceController {
 public PagoController(DomainService service){super(service,"pago");}
}
