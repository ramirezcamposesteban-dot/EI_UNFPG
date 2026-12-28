package pa4;
import java.util.*;
final class DomainSchema {
 record Meta(String pk,String state,List<String> visible,List<String> writable){}
 static final Map<String,Meta> TABLES=Map.ofEntries(Map.entry("libro",new Meta("codlib","estlib",List.of("codlib","isbnlib","titlib","autlib","deslib","estlib","codcatl","codedi"),List.of("isbnlib","titlib","autlib","deslib","codcatl","codedi"))),
Map.entry("ejemplarlibro",new Meta("codeje","esteje",List.of("codeje","codlib","codejemplar","estadoeje","esteje"),List.of("codlib","codejemplar","estadoeje"))),
Map.entry("prestamolibro",new Meta("numpre","estpre",List.of("numpre","fecpre","fecdpre","devpre","estpre","codalu","codeje","codestl"),List.of("fecpre","fecdpre","devpre","codalu","codeje","codestl"))));

}
