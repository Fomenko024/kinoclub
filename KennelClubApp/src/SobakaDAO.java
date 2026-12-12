import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SobakaDAO {
    public List<Sobaka> getAllSobaki() throws SQLException {
        List<Sobaka> list = new ArrayList<>();
        String sql =
            "SELECT s.`id_Собаки`, s.`Кличка`, p.`Название`, CONCAT(v.`Фамилия`, ' ', v.`Имя`), s.`Номер клейма`, s.`Дата рождения`, s.`Пол` FROM `собаки` s "
          + "LEFT JOIN `породы` p ON p.`id_Породы` = s.`id_Породы` "
          + "LEFT JOIN `владельцы` v ON v.`id_Владельца` = s.`id_Владельца` "
          + "ORDER BY s.`id_Собаки` ";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Sobaka(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7)));
            }
        }
        return list;
    }
}
