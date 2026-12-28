package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("areaempleo",new Meta("codare","estare",List.of("codare","nomare","estare"),List.of("nomare"))),
Map.entry("bloque",new Meta("codblo","estblo",List.of("codblo","nomblo","estblo"),List.of("nomblo"))),
Map.entry("cargo",new Meta("codcar","estcar",List.of("codcar","nomcar","estcar"),List.of("nomcar"))),
Map.entry("categorialibro",new Meta("codcatl","estcatl",List.of("codcatl","nomcatl","estcatl"),List.of("nomcatl"))),
Map.entry("conceptopago",new Meta("codconp","estconp",List.of("codconp","nomconp","desconp","estconp"),List.of("nomconp","desconp"))),
Map.entry("diasemana",new Meta("coddias","estdias",List.of("coddias","nomdias","estdias"),List.of("nomdias"))),
Map.entry("distrito",new Meta("coddis","estdis",List.of("coddis","nomdis","estdis"),List.of("nomdis"))),
Map.entry("editorial",new Meta("codedi","estedi",List.of("codedi","nomedi","estedi"),List.of("nomedi"))),
Map.entry("estadoaula",new Meta("codesta","estesta",List.of("codesta","nomesta","estesta"),List.of("nomesta"))),
Map.entry("estadocivil",new Meta("codestc","estestc",List.of("codestc","nomestc","estestc"),List.of("nomestc"))),
Map.entry("estadomatricula",new Meta("codestm","estestm",List.of("codestm","nomestm","estestm"),List.of("nomestm"))),
Map.entry("estadopago",new Meta("codestp","estestp",List.of("codestp","nomestp","estestp"),List.of("nomestp"))),
Map.entry("estadoprestamolibro",new Meta("codestl","estestl",List.of("codestl","nomestl","estestl"),List.of("nomestl"))),
Map.entry("gradoinstruccion",new Meta("codgrai","estgrai",List.of("codgrai","nomgrai","estgrai"),List.of("nomgrai"))),
Map.entry("metodopago",new Meta("codmetp","estmetp",List.of("codmetp","nommetp","estmetp"),List.of("nommetp"))),
Map.entry("rollms",new Meta("codroll","estroll",List.of("codroll","nomroll","estroll"),List.of("nomroll"))),
Map.entry("sexo",new Meta("codsex","estsex",List.of("codsex","nomsex","estsex"),List.of("nomsex"))),
Map.entry("tipoaula",new Meta("codtipa","esttipa",List.of("codtipa","nomtipa","esttipa"),List.of("nomtipa"))),
Map.entry("tipocalificacion",new Meta("codtipc","esttipc",List.of("codtipc","nomtipc","esttipc"),List.of("nomtipc"))),
Map.entry("tipodocumento",new Meta("codtipd","esttipd",List.of("codtipd","nomtipd","esttipd"),List.of("nomtipd"))),
Map.entry("tipomatricula",new Meta("codtipm","esttipm",List.of("codtipm","nomtipm","destipm","esttipm"),List.of("nomtipm","destipm"))),
Map.entry("ubicacion",new Meta("codubi","estubi",List.of("codubi","nomubi","desubi","estubi"),List.of("nomubi","desubi"))));

}
