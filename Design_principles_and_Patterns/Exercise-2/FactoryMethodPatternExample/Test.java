import Concrete.*;
import ConcreteInterface.*;
import Factory.*;
public class Test {
    public static void main(String[] args) {
        Document document = ExcelDocumentFactory.createDocument();
    }
}