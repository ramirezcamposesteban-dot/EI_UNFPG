package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("alumno",new Meta("codalu","estalu",List.of("codalu","nomalu","apepalu","apemalu","fecnac","numdoc","nacalu","diralu","telalu","celalu","coralu","estalu","crealu","coddis","codsex","codtipd","codestc"),List.of("nomalu","apepalu","apemalu","fecnac","numdoc","nacalu","diralu","telalu","celalu","coralu","coddis","codsex","codtipd","codestc"))),
Map.entry("docente",new Meta("coddoc","estdoc",List.of("coddoc","nomdoc","apepdoc","apemdoc","fecnac","numdoc","nacdoc","dirdoc","teldoc","celdoc","cordoc","estdoc","credoc","suedoc","coddis","codsex","codtipd","codestc"),List.of("nomdoc","apepdoc","apemdoc","fecnac","numdoc","nacdoc","dirdoc","teldoc","celdoc","cordoc","suedoc","coddis","codsex","codtipd","codestc"))),
Map.entry("docentegrado",new Meta("","",List.of("coddoc","codgrai","institucion","anioobtencion","nomesp"),List.of())),
Map.entry("empleado",new Meta("codemp","estemp",List.of("codemp","nomemp","apepemp","apememp","fecnac","numdoc","nacemp","diremp","telemp","celemp","coremp","estemp","creemp","sueemp","codare","codcar","coddis","codsex","codtipd","codestc"),List.of("nomemp","apepemp","apememp","fecnac","numdoc","nacemp","diremp","telemp","celemp","coremp","sueemp","codare","codcar","coddis","codsex","codtipd","codestc"))),
Map.entry("empleadogrado",new Meta("","",List.of("codemp","codgrai","institucion","anioobtencion","nomesp"),List.of())));

}
