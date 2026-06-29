package factory;
import concret.Document;
import concret.WordDocument;

public class WordFactory extends DocumentFactory{
    @Override
    public Document createDocument(){
        return new WordDocument();
    }
}
