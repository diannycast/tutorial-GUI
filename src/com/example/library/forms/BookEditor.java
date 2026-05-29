package com.example.library.forms;

import com.example.library.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookEditor extends JFrame {

    private JPanel contentPane;
    private JTextField authorNameField;
    private JComboBox<Genre> genreComboBox;
    private JTextField bookNameField;
    private JCheckBox isTakenCheckBox;
    private JButton buttonSave;
    private JButton buttonCancel;

    private Library library;
    private SaveButtonListener saveButtonListener;

    public BookEditor() {
        library = new Library();

        setTitle("Book Editor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        pack();


        populateGenreComboBox();


        setLocationRelativeTo(null);

        buttonSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveChanges();
            }
        });


        buttonCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelChanges();
            }
        });


        setVisible(true);
    }

    public void setSaveButtonListener(SaveButtonListener listener) {
        this.saveButtonListener = listener;
    }

    private void saveChanges() {
        String authorName = authorNameField.getText();
        String bookName = bookNameField.getText();
        Genre genre = (Genre) genreComboBox.getSelectedItem();
        boolean isTaken = isTakenCheckBox.isSelected();

        Author author = new Author(authorName, "");

        Book book = new Book(author, genre, null, bookName);
        book.setTaken(isTaken);


        if (saveButtonListener != null) {
            saveButtonListener.onSaveClicked(book);
        }

        // Limpia los campos después de guardar
        authorNameField.setText("");
        bookNameField.setText("");
        genreComboBox.setSelectedIndex(0);
        isTakenCheckBox.setSelected(false);
    }

    private void cancelChanges() {

        authorNameField.setText("");
        bookNameField.setText("");
        genreComboBox.setSelectedIndex(0);
        isTakenCheckBox.setSelected(false);
    }

    private void populateGenreComboBox() {
        DefaultComboBoxModel<Genre> comboBoxModel = (DefaultComboBoxModel<Genre>) genreComboBox.getModel();


        for (Genre genre : Genre.values()) {
            comboBoxModel.addElement(genre);
        }
    }
}