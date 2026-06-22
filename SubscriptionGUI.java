/**
 * The SubscriptionGUI class provides a graphical user interface for managing
 * AI model subscription plans. It allows users to add Personal and Pro plans,
 * display all stored plans, send prompts to a selected model, manage team
 * members for Pro plans, check plan types, and save/load plan data to and
 * from a file using Java serialization. The interface is built using Java
 * Swing components and uses an ArrayList to store AIModel objects at runtime.
 *
 * @author Pradip
 * @version 5/9/2026
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.io.*;   // for file handling

// GUI to manage subscriptions
public class SubscriptionGUI extends JFrame {

    private ArrayList<AIModel> plans = new ArrayList<>();
    private JTextField tfModelName, tfPrice, tfParameterCount, tfContextWindow,
                       tfPromptsQuota, tfTeamSlots, tfPromptText, tfResponseLength,
                       tfTeamMemberName, tfIndexNumber;
    private JTextArea displayArea;

    public SubscriptionGUI() {
        setTitle("AI Subscription Manager");
        setSize(750, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ── Input fields panel ──
        JPanel inputPanel = new JPanel(new GridLayout(10, 2));

        tfModelName      = new JTextField();
        tfPrice          = new JTextField();
        tfParameterCount = new JTextField();
        tfContextWindow  = new JTextField();
        tfPromptsQuota   = new JTextField();
        tfTeamSlots      = new JTextField();
        tfPromptText     = new JTextField();
        tfResponseLength = new JTextField();
        tfTeamMemberName = new JTextField();
        tfIndexNumber    = new JTextField();

        // Helper to create sky-blue labels
        // (inline lambda used for brevity)
        java.util.function.Function<String, JLabel> lbl = text -> {
            JLabel l = new JLabel(text);
            l.setOpaque(true);
            return l;
        };

        inputPanel.add(lbl.apply("Model Name:"));      inputPanel.add(tfModelName);
        inputPanel.add(lbl.apply("Price:"));            inputPanel.add(tfPrice);
        inputPanel.add(lbl.apply("Parameter Count:"));  inputPanel.add(tfParameterCount);
        inputPanel.add(lbl.apply("Context Window:"));   inputPanel.add(tfContextWindow);
        inputPanel.add(lbl.apply("Prompts Quota:"));    inputPanel.add(tfPromptsQuota);
        inputPanel.add(lbl.apply("Team Slots:"));       inputPanel.add(tfTeamSlots);
        inputPanel.add(lbl.apply("Prompt Text:"));      inputPanel.add(tfPromptText);
        inputPanel.add(lbl.apply("Response Length:"));  inputPanel.add(tfResponseLength);
        inputPanel.add(lbl.apply("Team Member Name:")); inputPanel.add(tfTeamMemberName);
        inputPanel.add(lbl.apply("Index Number:"));     inputPanel.add(tfIndexNumber);

        add(inputPanel, BorderLayout.NORTH);

        // ── Personal Plan Section ──
        JPanel personalPanel = new JPanel(new FlowLayout());
        personalPanel.setBorder(BorderFactory.createTitledBorder("Personal Plan"));
        JButton btnAddPersonal = new JButton("Add Personal Plan");
        btnAddPersonal.setPreferredSize(new Dimension(160, 30));
        personalPanel.add(btnAddPersonal);

        // ── Pro Plan Section ──
        JPanel proPanel = new JPanel(new FlowLayout());
        proPanel.setBorder(BorderFactory.createTitledBorder("Pro Plan"));
        JButton btnAddPro = new JButton("Add Pro Plan");
        btnAddPro.setPreferredSize(new Dimension(160, 30));
        proPanel.add(btnAddPro);

        // ── Actions Section ──
        JPanel actionPanel = new JPanel(new FlowLayout());
        actionPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        JButton btnDisplayAll = new JButton("Display All");
        btnDisplayAll.setPreferredSize(new Dimension(120, 30));
        JButton btnClear = new JButton("Clear");
        btnClear.setPreferredSize(new Dimension(120, 30));
        JButton btnGivePrompt = new JButton("Give Prompt");
        btnGivePrompt.setPreferredSize(new Dimension(120, 30));
        JButton btnAddTeam = new JButton("Add Team Member");
        btnAddTeam.setPreferredSize(new Dimension(140, 30));
        JButton btnCheckType = new JButton("Check Plan Type");
        btnCheckType.setPreferredSize(new Dimension(140, 30));
        JButton btnSave = new JButton("Save to File");
        btnSave.setPreferredSize(new Dimension(140, 30));
        JButton btnLoad = new JButton("Load from File");
        btnLoad.setPreferredSize(new Dimension(140, 30));
        JButton btnBuyPrompts = new JButton("Buy Prompts");
        btnBuyPrompts.setPreferredSize(new Dimension(140, 30));

        actionPanel.add(btnDisplayAll);
        actionPanel.add(btnClear);
        actionPanel.add(btnGivePrompt);
        actionPanel.add(btnAddTeam);
        actionPanel.add(btnCheckType);
        actionPanel.add(btnSave);
        actionPanel.add(btnLoad);
        actionPanel.add(btnBuyPrompts);

        // ── Combine sections vertically ──
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1));
        buttonPanel.add(personalPanel);
        buttonPanel.add(proPanel);
        buttonPanel.add(actionPanel);

        add(buttonPanel, BorderLayout.CENTER);

        // ── Output area ──
        displayArea = new JTextArea();
        displayArea.setRows(12);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setPreferredSize(new Dimension(680, 200));
        scrollPane.setBorder(BorderFactory.createTitledBorder("Output"));
        add(scrollPane, BorderLayout.SOUTH);

        // ── Button action listeners ──
        btnAddPersonal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addPersonalPlan();
            }
        });

        btnAddPro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addProPlan();
            }
        });

        btnDisplayAll.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayAll();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
        
        btnGivePrompt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                givePrompt();
            }
        });
        
        btnAddTeam.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTeamMember();
            }
        });
        
        btnCheckType.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkPlanType();
            }
        });
        
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveToFile();
            }
        });
        
        btnLoad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadFromFile();
            }
        });
        
        btnBuyPrompts.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buyPrompts(); 
            }
        });
    }

    // Helper: validate and return index, or -1 on error
    private int getIndex() {
        try {
            int idx = Integer.parseInt(tfIndexNumber.getText());
            if (idx < 0 || idx >= plans.size()) {
                JOptionPane.showMessageDialog(this, "Index out of range.");
                return -1;
            }
            return idx;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid index.");
            return -1;
        }
    }

    private void addPersonalPlan() {
        plans.add(new PersonalPlan(
            tfModelName.getText(),
            Double.parseDouble(tfPrice.getText()),
            Integer.parseInt(tfParameterCount.getText()),
            Integer.parseInt(tfContextWindow.getText()),
            Integer.parseInt(tfPromptsQuota.getText())));
        displayArea.append("Personal Plan added.\n");
    }

    private void addProPlan() {
        plans.add(new ProPlan(
            tfModelName.getText(),
            Double.parseDouble(tfPrice.getText()),
            Integer.parseInt(tfParameterCount.getText()),
            Integer.parseInt(tfContextWindow.getText()),
            Integer.parseInt(tfTeamSlots.getText())));
        displayArea.append("Pro Plan added.\n");
    }

    private void displayAll() {
        displayArea.setText("");
        for (int i = 0; i < plans.size(); i++) {
            displayArea.append("Index " + i + ":\n" + plans.get(i).display() + "\n\n");
        }
    }

    private void clearFields() {
        tfModelName.setText("");
        tfPrice.setText("");
        tfParameterCount.setText("");
        tfContextWindow.setText("");
        tfPromptsQuota.setText("");
        tfTeamSlots.setText("");
        tfPromptText.setText("");
        tfResponseLength.setText("");
        tfTeamMemberName.setText("");
        tfIndexNumber.setText("");
        displayArea.setText("");
    }

    private void givePrompt() {
        int index = getIndex();
        if (index != -1) {
            AIModel model  = plans.get(index);
            String  prompt = tfPromptText.getText();
            int     tokens = Integer.parseInt(tfResponseLength.getText());
            displayArea.append(model.enterPrompt(prompt, tokens) + "\n");
        }
    }

    private void addTeamMember() {
        int index = getIndex();
        if (index != -1) {
            AIModel model = plans.get(index);
            if (model instanceof ProPlan pro) {
                String member = tfTeamMemberName.getText();
                displayArea.append(pro.addTeamMember(member) + "\n");
            } else {
                JOptionPane.showMessageDialog(this, "Only Pro Plans support team collaboration.");
            }
        }
    }

    private void checkPlanType() {
        int index = getIndex();
        if (index != -1) {
            AIModel model = plans.get(index);
            if (model instanceof PersonalPlan) {
                JOptionPane.showMessageDialog(this, "Personal Plan");
            } else if (model instanceof ProPlan) {
                JOptionPane.showMessageDialog(this, "Pro Plan");
            } else {
                JOptionPane.showMessageDialog(this, "Unknown Plan Type");
            }
        }
    }

    // ── Buy Prompts ──
    private void buyPrompts() {
        int index = getIndex();
        if (index == -1) return;

        AIModel model = plans.get(index);

        // Only PersonalPlan has a prompts quota to top up
        if (!(model instanceof PersonalPlan personal)) {
            JOptionPane.showMessageDialog(this,
                "Buy Prompts is only available for Personal Plans.\n" +
                "Pro Plans have unlimited team usage.");
            return;
        }

        // Ask how many prompt packs to buy (1 pack = 50 prompts, $4.99 each)
        String input = JOptionPane.showInputDialog(this,
            "Current Prompts Quota: " + personal.getPromptsQuota() +
            "\n\nHow many prompt packs would you like to buy?" +
            "\n(1 pack = 50 prompts @ $4.99 each)",
            "Buy Prompts", JOptionPane.QUESTION_MESSAGE);

        if (input == null || input.trim().isEmpty()) return;  // cancelled

        try {
            int packs = Integer.parseInt(input.trim());
            if (packs <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive number of packs.");
                return;
            }

            int  promptsAdded = packs * 50;
            double totalCost  = packs * 4.99;

            // Confirm purchase
            int confirm = JOptionPane.showConfirmDialog(this,
                "You are about to buy " + packs + " pack(s):\n" +
                "  + " + promptsAdded + " prompts\n" +
                "  Total cost: $" + String.format("%.2f", totalCost) +
                "\n\nConfirm purchase?",
                "Confirm Purchase", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                personal.addPrompts(promptsAdded);
                displayArea.append("Purchase successful! Added " + promptsAdded +
                    " prompts to plan at index " + index +
                    ". New quota: " + personal.getPromptsQuota() +
                    " (charged $" + String.format("%.2f", totalCost) + ")\n");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number entered.");
        }
    }

    // ── File Handling Methods ──
    private void saveToFile() {
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("plans.dat"))) {
            oos.writeObject(plans);
            displayArea.append("Plans saved to file.\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream("plans.dat"))) {
            plans = (ArrayList<AIModel>) ois.readObject();
            displayArea.append("Plans loaded from file.\n");
            displayAll();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error loading file: " + e.getMessage());
        }
    }

    // Main method to launch the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SubscriptionGUI().setVisible(true));
    }
}