package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("rol",new Meta("codrol","estrol",List.of("codrol","nomrol","estrol"),List.of("nomrol"))),
Map.entry("usuario",new Meta("codusu","estusu",List.of("codusu","nomusu","corusu","creusu","estusu","codalu","coddoc","codemp"),List.of())),
Map.entry("usuariorol",new Meta("","",List.of("codusu","codrol"),List.of())));

}
