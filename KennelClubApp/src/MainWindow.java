import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

@SuppressWarnings("serial")
public class MainWindow extends JFrame {

    private JTabbedPane tabbedPane;
    private JTable tableVladelcy, tablePorody, tableTrenery, tableSobaki, tableZanyatiya;

    public MainWindow() {
        super("Система управления кинологическим клубом");

        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Проверяем подключение
        if (!Database.testConnection()) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось подключиться к базе данных kinoklub.\n\n"
                  + Database.getLastError() + "\n\n"
                  + "Проверьте: запущен ли MySQL (XAMPP), импортирована ли база kinoklub,\n"
                  + "лежит ли mysql-connector-j-8.0.33.jar в папке lib проекта.",
                    "Ошибка подключения", JOptionPane.ERROR_MESSAGE);
        }

        // Создаем таблицы
        tableVladelcy = new JTable();
        tablePorody = new JTable();
        tableTrenery = new JTable();
        tableSobaki = new JTable();
        tableZanyatiya = new JTable();

        // Создаем вкладки
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Владельцы", createTablePanel(tableVladelcy, "Владельцы"));
        tabbedPane.addTab("Породы", createTablePanel(tablePorody, "Породы"));
        tabbedPane.addTab("Тренеры", createTablePanel(tableTrenery, "Тренеры"));
        tabbedPane.addTab("Собаки", createTablePanel(tableSobaki, "Собаки"));
        tabbedPane.addTab("Занятия", createTablePanel(tableZanyatiya, "Занятия"));

        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");

        refreshButton.addActionListener(e -> loadAllData());
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        // Размещаем компоненты
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        // Загружаем данные при запуске
        loadAllData();
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    /** Модель таблицы, в которой ячейки нельзя редактировать. */
    private DefaultTableModel newModel(String... columns) {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (String col : columns) {
            model.addColumn(col);
        }
        return model;
    }

    private void loadAllData() {
        try {
            loadVladelcy();
            loadPorody();
            loadTrenery();
            loadSobaki();
            loadZanyatiya();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ошибка при загрузке данных:\n" + ex.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadVladelcy() throws SQLException {
        List<Vladelec> list = new VladelecDAO().getAllVladelcy();
        DefaultTableModel model = newModel("ID", "Фамилия", "Имя", "Отчество", "Телефон");
        for (Vladelec v : list) {
            model.addRow(new Object[]{v.getIdVladelca(), v.getFam(), v.getName(),
                    v.getOtchestvo(), v.getTelefon()});
        }
        tableVladelcy.setModel(model);
    }

    private void loadPorody() throws SQLException {
        List<Poroda> list = new PorodaDAO().getAllPorody();
        DefaultTableModel model = newModel("ID", "Название", "Группа", "Страна происхождения");
        for (Poroda p : list) {
            model.addRow(new Object[]{p.getIdPorody(), p.getNazvanie(), p.getGruppa(), p.getStrana()});
        }
        tablePorody.setModel(model);
    }

    private void loadTrenery() throws SQLException {
        List<Trener> list = new TrenerDAO().getAllTrenery();
        DefaultTableModel model = newModel("ID", "Фамилия", "Имя", "Специализация");
        for (Trener t : list) {
            model.addRow(new Object[]{t.getIdTrenera(), t.getFam(), t.getName(), t.getSpecializaciya()});
        }
        tableTrenery.setModel(model);
    }

    private void loadSobaki() throws SQLException {
        List<Sobaka> list = new SobakaDAO().getAllSobaki();
        DefaultTableModel model = newModel("ID", "Кличка", "Порода", "Владелец",
                "Номер клейма", "Дата рождения", "Пол");
        for (Sobaka s : list) {
            model.addRow(new Object[]{s.getIdSobaki(), s.getKlichka(), s.getPoroda(), s.getVladelec(),
                    s.getNomerKlejma(), s.getDataRozhdeniya(), s.getPol()});
        }
        tableSobaki.setModel(model);
    }

    private void loadZanyatiya() throws SQLException {
        List<Zanyatie> list = new ZanyatieDAO().getAllZanyatiya();
        DefaultTableModel model = newModel("ID", "Дата занятия", "Собака", "Тренер",
                "Тип занятия", "Стоимость");
        for (Zanyatie z : list) {
            model.addRow(new Object[]{z.getIdZanyatiya(), z.getDataZanyatiya(), z.getSobaka(),
                    z.getTrener(), z.getTip(), z.getStoimost()});
        }
        tableZanyatiya.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}
