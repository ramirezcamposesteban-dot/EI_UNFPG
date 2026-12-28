package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("facultad",new Meta("codfac","estfac",List.of("codfac","nomfac","desfac","estfac"),List.of("nomfac","desfac"))),
Map.entry("aula",new Meta("codaul","",List.of("codaul","nomaul","capaul","codubi","codtipa","codesta"),List.of("nomaul","capaul","codubi","codtipa","codesta"))),
Map.entry("periodoacademico",new Meta("codper","estper",List.of("codper","nomper","fecini","fecfin","desper","estper"),List.of("nomper","fecini","fecfin","desper"))),
Map.entry("programa",new Meta("codprog","estprog",List.of("codprog","nomprog","estprog","codfac"),List.of("nomprog","codfac"))),
Map.entry("planestudio",new Meta("codpla","estpla",List.of("codpla","nompla","despla","estpla","codprog"),List.of("nompla","despla","codprog"))),
Map.entry("curso",new Meta("codcur","",List.of("codcur","sercur","nomcur","crecur","blocur","codprog"),List.of("sercur","nomcur","crecur","blocur","codprog"))),
Map.entry("seccion",new Meta("codsec","",List.of("codsec","capsec","codcur","coddoc","codper"),List.of("capsec","codcur","coddoc","codper"))),
Map.entry("horario",new Meta("codhor","",List.of("codhor","codblo","codsec","coddias","codaul"),List.of("codblo","codsec","coddias","codaul"))),
Map.entry("matricula",new Meta("nummat","estmat",List.of("nummat","obsmat","fecmat","codalu","codestm","codtipm","codper","estmat"),List.of("obsmat","codalu","codestm","codtipm","codper"))),
Map.entry("detallematricula",new Meta("coddet","estdet",List.of("coddet","estdet","nummat","codsec"),List.of("nummat","codsec"))),
Map.entry("calificacion",new Meta("codcal","",List.of("codcal","feccal","nota","coddet","codsec","codtipc"),List.of("feccal","nota","coddet","codsec","codtipc"))),
Map.entry("asistencia",new Meta("codasis","",List.of("codasis","fecasis","presente","justificada","coddet","codsec"),List.of("fecasis","presente","justificada","coddet","codsec"))),
Map.entry("traslado",new Meta("codtra","esttras",List.of("codtra","progori","uniori","esttras","nummat"),List.of("progori","uniori","nummat"))));

}
