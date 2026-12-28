package pa4;
import java.util.*;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import pa4.DomainSchema.Meta;
@Repository
public class DomainRepository {
 private final JdbcTemplate jdbc;
 public DomainRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 private String cols(Meta m){return String.join(",",m.visible());}
 public List<Map<String,Object>> listar(String t,Meta m,int pagina,int limite){return jdbc.queryForList("SELECT "+cols(m)+" FROM "+t+(m.pk().isEmpty()?"":" ORDER BY "+m.pk())+" LIMIT ? OFFSET ?",limite,(long)pagina*limite);}
 public List<Map<String,Object>> buscar(String t,Meta m,long id){return jdbc.queryForList("SELECT "+cols(m)+" FROM "+t+" WHERE "+m.pk()+"=?",id);}
 public long crear(String t,Meta m,List<String> f,List<Object> values){var k=new GeneratedKeyHolder();jdbc.update(c->{var ps=c.prepareStatement("INSERT INTO "+t+" ("+String.join(",",f)+") VALUES ("+String.join(",",Collections.nCopies(f.size(),"?"))+")",new String[]{m.pk()});for(int i=0;i<f.size();i++)ps.setObject(i+1,values.get(i));return ps;},k);return Objects.requireNonNull(k.getKey(),"No se obtuvo la clave generada").longValue();}
 public void actualizar(String t,Meta m,long id,List<String> f,List<Object> values){var args=new ArrayList<Object>(values);args.add(id);jdbc.update("UPDATE "+t+" SET "+String.join(",",f.stream().map(c->c+"=?").toList())+" WHERE "+m.pk()+"=?",args.toArray());}
 public void estado(String t,Meta m,long id,boolean activo){jdbc.update("UPDATE "+t+" SET "+m.state()+"=? WHERE "+m.pk()+"=?",activo,id);}
}
