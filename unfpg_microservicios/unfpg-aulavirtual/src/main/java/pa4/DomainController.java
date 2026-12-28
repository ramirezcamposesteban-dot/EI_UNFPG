package pa4;
import java.util.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/aulavirtual")
public class DomainController {
 private final DomainService service;
 public DomainController(DomainService service){this.service=service;}
 @GetMapping public Set<String> tablas(){return service.tablas();}
}
