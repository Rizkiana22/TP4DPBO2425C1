import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;


public class ProductMenu extends JFrame {
    public static void main(String[] args) {
        // buat object window
        ProductMenu menu = new ProductMenu();

        // atur ukuran window
        menu.setSize(700, 600);

        // letakkan window di tengah layar
        menu.setLocationRelativeTo(null);

        // isi window
        menu.setContentPane((menu.mainPanel));

        // ubah warna background
        menu.getContentPane().setBackground(Color.WHITE);

        // tampilkan window
        menu.setVisible(true);

        // agar program ikut berhenti saat window diclose
        menu.setDefaultCloseOperation((JFrame.EXIT_ON_CLOSE));
    }

    // index baris yang diklik
    private int selectedIndex = -1;
    // list untuk menampung semua produk
    private ArrayList<Product> listProduct;

    private JPanel mainPanel;
    private JTextField idField;
    private JTextField namaField;
    private JTextField hargaField;
    private JTable productTable;
    private JButton addUpdateButton;
    private JButton cancelButton;
    private JComboBox<String> kategoriComboBox;
    private JButton deleteButton;
    private JLabel titleLabel;
    private JLabel idLabel;
    private JLabel namaLabel;
    private JLabel hargaLabel;
    private JLabel kategoriLabel;
    private JRadioButton Baru;
    private JRadioButton Bekas;
    private JLabel KondisiLabel;

    // constructor
    public ProductMenu() {
        // inisialisasi listProduct
        listProduct = new ArrayList<>();

        // isi listProduct
        populateList();

        // isi tabel produk
        productTable.setModel(setTable());

        // ubah styling title
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 20f));

        // atur isi combo box
        String[] kategoriData = {"???", "Laptop", "Smartphone", "Aksesoris", "Komponen", "Perangkat Rumah Tangga", "Lainnya"};
        kategoriComboBox.setModel((new DefaultComboBoxModel<>(kategoriData)));

        // group radio button kondisi untuk memastikan hanya satu yang bisa dipilih
        ButtonGroup kondisiGroup = new ButtonGroup();
        kondisiGroup.add(Baru);
        kondisiGroup.add(Bekas);

        // sembunyikan button delete
        deleteButton.setVisible(false);

        // saat tombol add/update ditekan
        addUpdateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(selectedIndex == -1){
                    insertData();
                }else{
                    updateData();
                }
            }
        });
        // saat tombol delete ditekan
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: tambahkan konfirmasi sebelum menghapus data
                int confirm = JOptionPane.showConfirmDialog(null, "Hapus data?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    deleteData();
                } else {
                    clearForm();
                }
            }
        });

        // saat tombol cancel ditekan
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        // saat salah satu baris tabel ditekan
        productTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // ubah selectedIndex menjadi baris tabel yang diklik
                selectedIndex = productTable.getSelectedRow();

                // simpan value textfield dan combo box
                String curId = productTable.getModel().getValueAt(selectedIndex, 1).toString();
                String curNama = productTable.getModel().getValueAt(selectedIndex,2).toString();
                String curHarga = productTable.getModel().getValueAt(selectedIndex,3).toString();
                String curKategori = productTable.getModel().getValueAt(selectedIndex,4).toString();
                String curKondisi = productTable.getModel().getValueAt(selectedIndex, 5).toString();

                // ubah isi textfield dan combo box
                idField.setText(curId);
                namaField.setText(curNama);
                hargaField.setText(curHarga);
                kategoriComboBox.setSelectedItem(curKategori);
                if(curKondisi.equals("Baru")){
                    Baru.setSelected(true);
                }else {
                    Bekas.setSelected(true);
                }

                // ubah button "Add" menjadi "Update"
                addUpdateButton.setText("Update");

                // tampilkan button delete
                deleteButton.setVisible(true);
            }
        });
    }

    public final DefaultTableModel setTable() {
        // tentukan kolom tabel
        Object[] cols = {"no", "ID Produk", "Nama", "Harga", "Kategori", "Kondisi"};

        // buat objek tabel dengan kolom yang sudah dibuat
        DefaultTableModel tmp = new DefaultTableModel(null, cols);

        // isi tabel dengan listProduct
        for(int i = 0; i < listProduct.size(); i++){
            Object[] row = { i + 1,
                    listProduct.get(i).getId(),
                    listProduct.get(i).getNama(),
                    String.format("%.2f", listProduct.get(i).getHarga()),
                    listProduct.get(i).getKategori(),
                    listProduct.get(i).getKondisi()
            };
            tmp.addRow(row);
        }
        return tmp; // return juga harus diganti
    }

    public void insertData() { // usage
        try {
            // ambil value dari textField dan combobox
            String id = idField.getText();
            String nama = namaField.getText();
            double harga = Double.parseDouble(hargaField.getText());
            String kategori = kategoriComboBox.getSelectedItem().toString();
            String kondisi = Baru.isSelected() ? "Baru" : "Bekas";

            // tambahkan data ke dalam List
            listProduct.add(new Product(id, nama, harga, kategori, kondisi));

            // update tabel
            productTable.setModel(setTable());

            // bersihkan form
            clearForm();

            // feedback
            System.out.println("Insert berhasil!");
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public void updateData() {
        try{
            // ambil data dari form
            String id = idField.getText();
            String nama = namaField.getText();
            double harga = Double.parseDouble(hargaField.getText());
            String kategori = kategoriComboBox.getSelectedItem().toString();
            String kondisi = Baru.isSelected() ? "Baru" : "Bekas";

            // ubah data produk di list
            listProduct.get(selectedIndex).setId(id);
            listProduct.get(selectedIndex).setNama(nama);
            listProduct.get(selectedIndex).setHarga(harga);
            listProduct.get(selectedIndex).setKategori(kategori);
            listProduct.get(selectedIndex).setKondisi(kondisi);

            // update tabel
            productTable.setModel(setTable());

            // bersihkan form
            clearForm();

            // feedback
            System.out.println("Update berhasil");
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        }catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(null, "Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    public void deleteData() {
        // hapus data dari list
        listProduct.remove(selectedIndex);

        // update tabel
        productTable.setModel(setTable());

        // bersihkan form
        clearForm();

        // feedback
        System.out.println("Delete berhasil");
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
    }

    public void clearForm() {
        // kosongkan semua texfield dan combo box
        idField.setText("");
        namaField.setText("");
        hargaField.setText("");
        kategoriComboBox.setSelectedItem(0);

        // kosongkan radio button kondisi
        Baru.setSelected(false);
        Bekas.setSelected(false);

        // ubah button "Update" menjadi "Add"
        addUpdateButton.setText("Add");

        // sembunyikan button delete
        deleteButton.setVisible(false);

        // ubah selectedIndex menjadi -1 (tidak ada baris yang dipilih)
        selectedIndex = -1;
    }

    // panggil prosedur ini untuk mengisi list produk
    private void populateList() {
        listProduct.add(new Product("E001", "Laptop Asus ROG Strix G15", 18500000.0, "Laptop", "Baru"));
        listProduct.add(new Product("E002", "Laptop Lenovo ThinkPad X1", 14900000.0, "Laptop", "Bekas"));
        listProduct.add(new Product("E003", "Smartphone Samsung S23 Ultra", 17900000.0, "Smartphone", "Baru"));
        listProduct.add(new Product("E004", "Smartphone iPhone 14 Pro", 19900000.0, "Smartphone", "Bekas"));
        listProduct.add(new Product("E005", "Mouse Logitech MX Master 3", 1350000.0, "Aksesoris", "Baru"));
        listProduct.add(new Product("E006", "Keyboard Razer BlackWidow", 1750000.0, "Aksesoris", "Bekas"));
        listProduct.add(new Product("E007", "Headset HyperX Cloud II", 1200000.0, "Aksesoris", "Baru"));
        listProduct.add(new Product("E008", "Monitor LG Ultragear 27", 4250000.0, "Komponen", "Baru"));
        listProduct.add(new Product("E009", "SSD Samsung 980 PRO 1TB", 1650000.0, "Komponen", "Baru"));
        listProduct.add(new Product("E010", "RAM Corsair Vengeance 16GB", 950000.0, "Komponen", "Bekas"));
        listProduct.add(new Product("E011", "Smart TV LG OLED 55", 9500000.0, "Perangkat Rumah Tangga", "Baru"));
        listProduct.add(new Product("E012", "Kulkas Samsung Inverter 2 Pintu", 5200000.0, "Perangkat Rumah Tangga", "Bekas"));
        listProduct.add(new Product("E013", "Mesin Cuci Sharp Front Load", 4600000.0, "Perangkat Rumah Tangga", "Baru"));
        listProduct.add(new Product("E014", "Speaker Bluetooth JBL Charge 5", 2200000.0, "Aksesoris", "Baru"));
        listProduct.add(new Product("E015", "Proyektor Epson EB-X06", 5500000.0, "Lainnya", "Bekas"));
        listProduct.add(new Product("E016", "Drone DJI Mini 3 Pro", 12500000.0, "Lainnya", "Baru"));
    }

}