package factory;
import concret.Document;
import concret.ExcelDocument;

public class ExcelFactory extends DocumentFactory{
    @Override
    public Document createDocument(){
        return new ExcelDocument();
    }
}
