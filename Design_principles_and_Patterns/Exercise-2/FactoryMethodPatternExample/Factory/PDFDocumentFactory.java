public class PDFDocumentFactory extends DocumentFactory{
    public Document createDocument(){
        System.out.println("Creating PDF Document");
        return new PDFDocument();
    }
}