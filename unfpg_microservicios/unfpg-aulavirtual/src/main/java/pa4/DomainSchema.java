package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("cursolms",new Meta("codcurl","estcurl",List.of("codcurl","codpla","estcurl","codsec"),List.of("codpla","codsec"))),
Map.entry("evaluacionlms",new Meta("codeval","esteval",List.of("codeval","nomeval","deseval","feceval","esteval","codcurl"),List.of("nomeval","deseval","feceval","codcurl"))),
Map.entry("matriculalms",new Meta("nummatl","estmatl",List.of("nummatl","fecmatl","estmatl","codalu","codcurl","codroll"),List.of("fecmatl","codalu","codcurl","codroll"))));

}
