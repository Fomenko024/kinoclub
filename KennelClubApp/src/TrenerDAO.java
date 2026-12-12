import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TrenerDAO {
    public List<Trener> getAllTrenery() throws SQLException {
        List<Trener> list = new ArrayList<>();
        String sql =
            "SELECT `id_Тренера`, `Фамилия`, `Имя`, `Специализация` FROM `тренеры` ORDER BY `id_Тренера` ";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Trener(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
            }
        }
        return list;
    }
}
