import concret.Document;
import factory.DocumentFactory;
import factory.ExcelFactory;
import factory.PdfFactory;
import factory.WordFactory;

public class Test {
    public static void main(String[] args) {
        System.out.println("=== Factory Method Pattern Demo ===\n");
        
        System.out.println("Creating Excel Document:");
        DocumentFactory excelFactory = new ExcelFactory();
        Document excelDoc = excelFactory.createDocument();
        excelDoc.display();
        
        System.out.println();
        
        System.out.println("Creating PDF Document:");
        DocumentFactory pdfFactory = new PdfFactory();
        Document pdfDoc = pdfFactory.createDocument();
        pdfDoc.display();
        
        System.out.println();
        
        System.out.println("Creating Word Document:");
        DocumentFactory wordFactory = new WordFactory();
        Document wordDoc = wordFactory.createDocument();
        wordDoc.display();
    }
}
