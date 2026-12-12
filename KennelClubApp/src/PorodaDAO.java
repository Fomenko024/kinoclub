import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PorodaDAO {
    public List<Poroda> getAllPorody() throws SQLException {
        List<Poroda> list = new ArrayList<>();
        String sql =
            "SELECT `id_Породы`, `Название`, `Группа`, `Страна происхождения` FROM `породы` ORDER BY `id_Породы` ";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Poroda(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
            }
        }
        return list;
    }
}
