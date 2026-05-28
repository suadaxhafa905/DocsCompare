package org.example.service;

import org.apache.poi.xwpf.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;

public class WordCompareService {

    public void compareAndReplace(String oldFile, String newFile, String outputFile) throws Exception {
        try (
                XWPFDocument oldDoc = new XWPFDocument(new FileInputStream(oldFile));
                XWPFDocument newDoc = new XWPFDocument(new FileInputStream(newFile))
        ) {
            replaceDifferentParagraphs(oldDoc, newDoc);
            comparePictures(oldDoc, newDoc);

            try (FileOutputStream out = new FileOutputStream(outputFile)) {
                oldDoc.write(out);
            }
        }
    }

    private void replaceDifferentParagraphs(XWPFDocument oldDoc, XWPFDocument newDoc) {
        List<XWPFParagraph> oldParagraphs = oldDoc.getParagraphs();
        List<XWPFParagraph> newParagraphs = newDoc.getParagraphs();

        int minSize = Math.min(oldParagraphs.size(), newParagraphs.size());

        for (int i = 0; i < minSize; i++) {
            String oldText = oldParagraphs.get(i).getText();
            String newText = newParagraphs.get(i).getText();

            if (!oldText.equals(newText)) {
                replaceParagraphText(oldParagraphs.get(i), newText);
                System.out.println("U zevendesua teksti ne paragrafin: " + (i + 1));
            }
        }

        if (newParagraphs.size() > oldParagraphs.size()) {
            for (int i = oldParagraphs.size(); i < newParagraphs.size(); i++) {
                XWPFParagraph paragraph = oldDoc.createParagraph();
                XWPFRun run = paragraph.createRun();
                run.setText(newParagraphs.get(i).getText());
                System.out.println("U shtua paragraf i ri: " + (i + 1));
            }
        }
    }

    private void replaceParagraphText(XWPFParagraph paragraph, String newText) {
        for (int i = paragraph.getRuns().size() - 1; i >= 0; i--) {
            paragraph.removeRun(i);
        }

        XWPFRun run = paragraph.createRun();
        run.setText(newText);
    }

    private void comparePictures(XWPFDocument oldDoc, XWPFDocument newDoc) {
        List<XWPFPictureData> oldPictures = oldDoc.getAllPictures();
        List<XWPFPictureData> newPictures = newDoc.getAllPictures();

        int minSize = Math.min(oldPictures.size(), newPictures.size());

        for (int i = 0; i < minSize; i++) {
            byte[] oldImage = oldPictures.get(i).getData();
            byte[] newImage = newPictures.get(i).getData();

            if (!Arrays.equals(oldImage, newImage)) {
                System.out.println("Figura ndryshon ne pozicionin: " + (i + 1));
                System.out.println("Shenim: zbulimi i figures funksionon; zevendesimi automatik i figures behet ne fazen tjeter.");
            }
        }

        if (oldPictures.size() != newPictures.size()) {
            System.out.println("Numri i figurave ndryshon.");
            System.out.println("Old document: " + oldPictures.size());
            System.out.println("New document: " + newPictures.size());
        }
    }
}
