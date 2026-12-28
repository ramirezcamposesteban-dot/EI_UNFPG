package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("ordenpago",new Meta("codordpag","estordpag",List.of("codordpag","fecordpag","monto","estordpag","nummat","codconp","codmetp","codestp"),List.of("fecordpag","monto","nummat","codconp","codmetp","codestp"))),
Map.entry("pago",new Meta("codpag","estpag",List.of("codpag","fecpag","montopag","estpag","codordpag"),List.of("fecpag","montopag","codordpag"))));

}
