package pa4;
import java.util.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import feign.FeignException;
@FeignClient(name="persona",url="http://localhost:8088") interface RelatedClient { @GetMapping("/api/persona/alumno/{id}") Map<String,Object> consultar(@PathVariable("id") long id); }
@RestController @RequestMapping("/api/aulavirtual/procesos") class Integration {
 private final DomainService local; private final RelatedClient remote;
 Integration(DomainService local,RelatedClient remote){this.local=local;this.remote=remote;}
 @GetMapping("/consulta-matricula-virtual/{id}") public Map<String,Object> consultar(@PathVariable long id){var a=local.buscar("matriculalms",id);try{return Map.of("matriculalms",a,"alumno",remote.consultar(((Number)a.get("codalu")).longValue()));}catch(FeignException e){throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Servicio relacionado no disponible o registro inexistente");} }
}
