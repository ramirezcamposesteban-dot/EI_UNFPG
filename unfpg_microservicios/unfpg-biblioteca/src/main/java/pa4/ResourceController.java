package pa4;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;
public abstract class ResourceController {
 private final DomainService service;
 private final String table;
 protected ResourceController(DomainService service,String table){this.service=service;this.table=table;}
 @GetMapping public List<Map<String,Object>> listar(@RequestParam(defaultValue="0") int pagina,@RequestParam(defaultValue="100") int limite){return service.listar(table,pagina,limite);}
 @GetMapping("/{id}") public Map<String,Object> buscar(@PathVariable long id){return service.buscar(table,id);}
 @PostMapping public ResponseEntity<Map<String,Object>> crear(@RequestBody Map<String,Object> body){return ResponseEntity.status(201).body(service.crear(table,body));}
 @PutMapping("/{id}") public Map<String,Object> actualizar(@PathVariable long id,@RequestBody Map<String,Object> body){return service.actualizar(table,id,body);}
 @DeleteMapping("/{id}") public Map<String,Object> baja(@PathVariable long id){return service.estado(table,id,false);}
 @PatchMapping("/{id}/habilitar") public Map<String,Object> alta(@PathVariable long id){return service.estado(table,id,true);}
 @ExceptionHandler(DataIntegrityViolationException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) public Map<String,String> error(){return Map.of("error","Datos invalidos, duplicados o referencias inexistentes");}
}
