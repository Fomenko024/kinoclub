import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ZanyatieDAO {
    public List<Zanyatie> getAllZanyatiya() throws SQLException {
        List<Zanyatie> list = new ArrayList<>();
        String sql =
            "SELECT z.`id_Занятия`, z.`Дата занятия`, s.`Кличка`, CONCAT(t.`Фамилия`, ' ', t.`Имя`), z.`Тип занятия`, z.`Стоимость` FROM `занятия` z "
          + "LEFT JOIN `собаки` s ON s.`id_Собаки` = z.`id_Собаки` "
          + "LEFT JOIN `тренеры` t ON t.`id_Тренера` = z.`id_Тренера` "
          + "ORDER BY z.`id_Занятия` ";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Zanyatie(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6)));
            }
        }
        return list;
    }
}
