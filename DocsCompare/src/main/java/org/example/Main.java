package org.example;

import org.example.service.WordCompareService;

public class Main {
    public static void main(String[] args) {
        String oldFile = "C:/Users/suada.xhafa/Desktop/RaportIT.docx";
        String newFile = "C:/Users/suada.xhafa/Desktop/Raportfinal.docx";
        String outputFile = "C:/Users/suada.xhafa/Desktop/output.docx";

        try {
            WordCompareService service = new WordCompareService();
            service.compareAndReplace(oldFile, newFile, outputFile);

            System.out.println("---------------------------------");
            System.out.println("Procesi perfundoi me sukses.");
            System.out.println("Dokumenti i ri u krijua tek:");
            System.out.println(outputFile);
            System.out.println("---------------------------------");
        } catch (Exception e) {
            System.out.println("Ndodhi nje gabim gjate krahasimit te dokumenteve.");
            e.printStackTrace();
        }
    }
}
