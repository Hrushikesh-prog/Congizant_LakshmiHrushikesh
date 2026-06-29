package factory;
import concret.Document;
import concret.PdfDocument;

public class PdfFactory extends DocumentFactory{
    @Override
    public Document createDocument(){
        return new PdfDocument();
    }
}
