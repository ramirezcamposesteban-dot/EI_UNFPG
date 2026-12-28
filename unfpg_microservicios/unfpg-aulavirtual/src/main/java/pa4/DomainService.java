package pa4;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pa4.DomainSchema.Meta;
import static pa4.DomainSchema.TABLES;
@Service
public class DomainService {
 private final DomainRepository repository;
 public DomainService(DomainRepository repository){this.repository=repository;}
 public Set<String> tablas(){return TABLES.keySet();}
 Meta meta(String t){var m=TABLES.get(t);if(m==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Tabla ajena al dominio");return m;}
 void key(Meta m){if(m.pk().isEmpty())throw new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED,"Clave compuesta: consultar listado");}
 public List<Map<String,Object>> listar(String t,int pagina,int limite){var m=meta(t);if(pagina<0||limite<1||limite>100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Paginacion invalida");return repository.listar(t,m,pagina,limite);}
 public Map<String,Object> buscar(String t,long id){var m=meta(t);key(m);var rows=repository.buscar(t,m,id);if(rows.isEmpty())throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro inexistente");return rows.get(0);}
 public Map<String,Object> crear(String t,Map<String,Object> body){var m=meta(t);key(m);var f=fields(m,body);validateRemote(t,body);var values=new ArrayList<Object>();for(var c:f)values.add(typed(t,c,body.get(c)));return buscar(t,repository.crear(t,m,f,values));}
 public Map<String,Object> actualizar(String t,long id,Map<String,Object> body){var m=meta(t);buscar(t,id);var f=fields(m,body);validateRemote(t,body);var values=new ArrayList<Object>();for(var c:f)values.add(typed(t,c,body.get(c)));repository.actualizar(t,m,id,f,values);return buscar(t,id);}
 public Map<String,Object> estado(String t,long id,boolean activo){var m=meta(t);buscar(t,id);if(m.state().isEmpty()||t.equals("usuario"))throw new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED,"Sin mantenimiento logico compatible");repository.estado(t,m,id,activo);return buscar(t,id);}
 Object typed(String t,String col,Object v){if(!(v instanceof String s))return v;try{return switch(t+"."+col){
case "evaluacionlms.feceval" -> java.sql.Timestamp.valueOf(s.replace("T"," "));
case "matriculalms.fecmatl" -> java.sql.Timestamp.valueOf(s.replace("T"," "));
 default -> v;};}catch(IllegalArgumentException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Fecha u hora invalida");}}
 void checkRemote(String url,Object id){try{new org.springframework.web.client.RestTemplate().getForObject(url+Long.parseLong(id.toString()),Map.class);}catch(org.springframework.web.client.HttpClientErrorException.NotFound e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Referencia externa inexistente");}catch(NumberFormatException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Referencia externa invalida");}catch(org.springframework.web.client.RestClientException e){throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Servicio relacionado no disponible");}}
 void validateRemote(String t,Map<String,Object> body){
if(t.equals("cursolms") && body.containsKey("codpla") && body.get("codpla")!=null) checkRemote("http://localhost:8181/api/academico/planestudio/",body.get("codpla"));
if(t.equals("cursolms") && body.containsKey("codsec") && body.get("codsec")!=null) checkRemote("http://localhost:8181/api/academico/seccion/",body.get("codsec"));
if(t.equals("matriculalms") && body.containsKey("codalu") && body.get("codalu")!=null) checkRemote("http://localhost:8088/api/persona/alumno/",body.get("codalu"));
if(t.equals("matriculalms") && body.containsKey("codroll") && body.get("codroll")!=null) checkRemote("http://localhost:8192/api/catalogo/rollms/",body.get("codroll"));
 }
 List<String> fields(Meta m,Map<String,Object> body){if(m.writable().isEmpty())throw new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED,"Solo lectura");if(body.isEmpty()||!m.writable().containsAll(body.keySet()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Campos permitidos: "+m.writable());for(var v:body.values())if(v instanceof String s && s.isBlank() || v instanceof Map || v instanceof List)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Valor invalido");return new ArrayList<>(body.keySet());}

}
