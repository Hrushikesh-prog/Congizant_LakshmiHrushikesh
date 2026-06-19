import java.util.Scanner;
public class Main{
    public static void main(String args[]){
        Product p = new Product();
        Scanner sc = new Scanner(System.in);
        int numberOfProducts = sc.nextInt();
        Product products[] = new Product[numberOfProducts];
        for(int i = 0; i < numberOfProducts; i++){
            int productId = sc.nextInt();
            String category = sc.nextLine();
            String productName = sc.nextLine();
            Product p = new Product(productId,productName,category);
            products[i] = p;
        }
    }
}