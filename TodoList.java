import javax.swing.*;
import java.awt.event.*;

public class TodoList extends JFrame {

    DefaultListModel<String> model;
    JList<String> taskList;
    JTextField taskField;
    JButton addBtn, deleteBtn;

    TodoList() {

        setTitle("To-Do List");

        taskField = new JTextField();
        taskField.setBounds(20,20,200,30);

        addBtn = new JButton("Add");
        addBtn.setBounds(230,20,80,30);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(320,20,80,30);

        model = new DefaultListModel<>();
        taskList = new JList<>(model);

        JScrollPane sp = new JScrollPane(taskList);
        sp.setBounds(20,70,380,200);

        add(taskField);
        add(addBtn);
        add(deleteBtn);
        add(sp);

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String task = taskField.getText();

                if (!task.isEmpty()) {
                    model.addElement(task);
                    taskField.setText("");
                }
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int index = taskList.getSelectedIndex();

                if (index != -1) {
                    model.remove(index);
                }
            }
        });

        setSize(450,350);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new TodoList();
    }
}