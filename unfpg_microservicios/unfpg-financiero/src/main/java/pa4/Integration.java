package pa4;
import java.util.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import feign.FeignException;
@FeignClient(name="academico",url="http://localhost:8181") interface RelatedClient { @GetMapping("/api/academico/matricula/{id}") Map<String,Object> consultar(@PathVariable("id") long id); }
@RestController @RequestMapping("/api/financiero/procesos") class Integration {
 private final DomainService local; private final RelatedClient remote;
 Integration(DomainService local,RelatedClient remote){this.local=local;this.remote=remote;}
 @GetMapping("/consulta-deuda/{id}") public Map<String,Object> consultar(@PathVariable long id){var a=local.buscar("ordenpago",id);try{return Map.of("ordenpago",a,"matricula",remote.consultar(((Number)a.get("nummat")).longValue()));}catch(FeignException e){throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Servicio relacionado no disponible o registro inexistente");} }
}
