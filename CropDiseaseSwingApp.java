import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;

class Pesticide {
    String name, dosage, schedule;
    Pesticide(String name, String dosage, String schedule) {
        this.name = name;
        this.dosage = dosage;
        this.schedule = schedule;
    }
}

class Disease {
    String name, symptoms;
    List<Pesticide> pesticides = new ArrayList<>();
    Disease(String name, String symptoms) {
        this.name = name;
        this.symptoms = symptoms;
    }
    void addPesticide(Pesticide p) {
        pesticides.add(p);
    }
}

class Crop {
    String name;
    List<Disease> diseases = new ArrayList<>();
    Crop(String name) {
        this.name = name;
    }
    void addDisease(Disease d) {
        diseases.add(d);
    }
}

public class CropDiseaseSwingApp extends JFrame {
    private JComboBox<String> cropComboBox, diseaseComboBox;
    private JTextArea resultArea;
    private List<Crop> crops;

    public CropDiseaseSwingApp() {
        setTitle("Crop Disease & Pesticide Recommendation");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        crops = createSampleData();

        cropComboBox = new JComboBox<>();
        for (Crop c : crops) cropComboBox.addItem(c.name);
        add(new JLabel("Select Crop:"));
        add(cropComboBox);

        diseaseComboBox = new JComboBox<>();
        updateDiseases(0);
        add(new JLabel("Select Disease:"));
        add(diseaseComboBox);

        JButton recommendButton = new JButton("Get Recommendation");
        add(recommendButton);

        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        add(new JScrollPane(resultArea));

        cropComboBox.addActionListener(e -> updateDiseases(cropComboBox.getSelectedIndex()));
        recommendButton.addActionListener(e -> showRecommendation());

        setVisible(true);
    }

    private void updateDiseases(int cropIndex) {
        diseaseComboBox.removeAllItems();
        Crop crop = crops.get(cropIndex);
        for (Disease d : crop.diseases) diseaseComboBox.addItem(d.name);
    }

    private void showRecommendation() {
        int cropIndex = cropComboBox.getSelectedIndex();
        int diseaseIndex = diseaseComboBox.getSelectedIndex();
        if (cropIndex >= 0 && diseaseIndex >= 0) {
            Crop selectedCrop = crops.get(cropIndex);
            Disease selectedDisease = selectedCrop.diseases.get(diseaseIndex);
            StringBuilder sb = new StringBuilder();
            sb.append("Disease: ").append(selectedDisease.name).append("\n");
            sb.append("Symptoms: ").append(selectedDisease.symptoms).append("\n\n");
            sb.append("Recommended Pesticides:\n");
            for (Pesticide p : selectedDisease.pesticides) {
                sb.append("- ").append(p.name)
                  .append(" | Dosage: ").append(p.dosage)
                  .append(" | Schedule: ").append(p.schedule)
                  .append("\n");
            }
            resultArea.setText(sb.toString());
        }
    }

    private List<Crop> createSampleData() {
        Crop wheat = new Crop("Wheat");
        Disease rust = new Disease("Rust", "Orange spots on leaves");
        rust.addPesticide(new Pesticide("Fungicide A", "2ml/L", "Spray every 10 days"));
        wheat.addDisease(rust);

        Crop rice = new Crop("Rice");
        Disease blast = new Disease("Blast", "Lesions on rice leaves");
        blast.addPesticide(new Pesticide("Fungicide B", "3ml/L", "Spray every 7 days"));
        rice.addDisease(blast);

        return Arrays.asList(wheat, rice);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CropDiseaseSwingApp::new);
    }
}
