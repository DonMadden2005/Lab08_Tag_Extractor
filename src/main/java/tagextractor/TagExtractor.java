package tagextractor;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

public class TagExtractor extends JFrame {

    private JTextArea textArea;
    private JLabel fileLabel;
    private File textFile;
    private File stopFile;
    private Set<String> stopWords;
    private Map<String, Integer> tags;

    public TagExtractor() {
        super("Tag Extractor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLayout(new BorderLayout());

        // ---------- NORTH PANEL ----------
        JPanel topPanel = new JPanel();
        JButton selectTextBtn = new JButton("Select Text File");
        JButton selectStopBtn = new JButton("Select Stop Word File");
        topPanel.add(selectTextBtn);
        topPanel.add(selectStopBtn);
        add(topPanel, BorderLayout.NORTH);

        // ---------- CENTER ----------
        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // ---------- SOUTH PANEL ----------
        JPanel bottomPanel = new JPanel();
        JButton extractBtn = new JButton("Extract Tags");
        JButton saveBtn = new JButton("Save Results");
        fileLabel = new JLabel("No file selected");
        bottomPanel.add(extractBtn);
        bottomPanel.add(saveBtn);
        bottomPanel.add(fileLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        // ---------- EVENT HANDLERS ----------
        selectTextBtn.addActionListener(e -> selectTextFile());
        selectStopBtn.addActionListener(e -> selectStopFile());
        extractBtn.addActionListener(e -> extractTags());
        saveBtn.addActionListener(e -> saveResults());

        setVisible(true);
    }

    private void selectTextFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            textFile = chooser.getSelectedFile();
            fileLabel.setText("Text file: " + textFile.getName());
        }
    }

    private void selectStopFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            stopFile = chooser.getSelectedFile();
        }
    }

    private void extractTags() {
        if (textFile == null || stopFile == null) {
            JOptionPane.showMessageDialog(this, "Please select both files first!");
            return;
        }

        try {
            stopWords = StopWordLoader.loadStopWords(stopFile);
            tags = TagProcessor.extractTags(textFile, stopWords);

            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Integer> entry : tags.entrySet()) {
                sb.append(String.format("%-20s : %d%n", entry.getKey(), entry.getValue()));
            }

            textArea.setText(sb.toString());
            JOptionPane.showMessageDialog(this, "Tag extraction complete!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void saveResults() {
        if (tags == null || tags.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No tags to save!");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File saveFile = chooser.getSelectedFile();
            try {
                FileUtils.saveResults(saveFile, tags);
                JOptionPane.showMessageDialog(this, "Results saved successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TagExtractor::new);
    }
}
