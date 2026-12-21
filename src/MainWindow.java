import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.util.ArrayList;

public class MainWindow extends JFrame {
    private File current;
    private JTextField currentDirPath = new JTextField();
    private DefaultListModel<String> displayedFiles = new DefaultListModel<>();
    private JList<String> fileList = new JList<>(displayedFiles);
    private JLabel info = new JLabel("Select a file ");

    private ArrayList<File> items = new ArrayList<>();
    private ArrayList<JRadioButton> buttons = new ArrayList<>();

    public MainWindow() {
        super("File Navigator");

        currentDirPath.setEditable(false);
        fileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(currentDirPath, BorderLayout.NORTH);
        add(new JScrollPane(fileList), BorderLayout.CENTER);
        add(createRightPanel(), BorderLayout.EAST);
        add(info, BorderLayout.SOUTH);

        addEvents();
        openFolder(AppState.load());

        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
    }

    private JPanel createRightPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        ButtonGroup group = new ButtonGroup();
        File[] roots = File.listRoots();

        for (File root : roots) {
            JRadioButton button = new JRadioButton(root.getAbsolutePath());
            button.addActionListener(event -> openFolder(root));

            group.add(button);
            panel.add(button);
            buttons.add(button);
        }
        return panel;
    }

    private void addEvents() {
        fileList.addListSelectionListener(event -> {
            int index = fileList.getSelectedIndex();
            if (index != -1) {
                info.setText(FileHelper.getFileInfo(items.get(index)));
            }
        });


        fileList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                int index = fileList.getSelectedIndex();
                if (event.getClickCount() == 2 && index != -1) {
                    File selected = items.get(index);
                    if (selected.isDirectory()) {
                        openFolder(selected);
                    }
                }
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                AppState.save(current);
                dispose();
            }
        });
    }

    private void openFolder(File folder) {
        File[] files = folder.listFiles();
        if (files == null) {
            info.setText("No access: " + folder.getAbsolutePath());
            return;
        }

        FileHelper.sortFiles(files);

        displayedFiles.clear();
        items.clear();

        File parent = folder.getParentFile();
        if (parent != null) {
            displayedFiles.addElement("[..]");
            items.add(parent);
        }

        for (File file : files) {
            String label = file.isDirectory() ? "[" + file.getName() + "]" : file.getName();
            displayedFiles.addElement(label);
            items.add(file);
        }

        current = folder;
        currentDirPath.setText(current.getAbsolutePath());
        info.setText("Folder: " + current.getAbsolutePath());

        for (JRadioButton button : buttons) {
            if (current.getAbsolutePath().startsWith(button.getText())) {
                button.setSelected(true);
                break;
            }
        }
    }
}