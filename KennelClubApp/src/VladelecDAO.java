import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VladelecDAO {
    public List<Vladelec> getAllVladelcy() throws SQLException {
        List<Vladelec> list = new ArrayList<>();
        String sql =
            "SELECT `id_Владельца`, `Фамилия`, `Имя`, `Отчество`, `Телефон` FROM `владельцы` ORDER BY `id_Владельца` ";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Vladelec(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)));
            }
        }
        return list;
    }
}
