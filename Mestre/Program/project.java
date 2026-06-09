package Mestre.Program;

import Mestre.entities.ImportedProduct;
import Mestre.entities.UsedProduct;
import Mestre.entities.product;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class project {
    static void main() {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat data = new SimpleDateFormat("dd/MM/yyyy");
        List<product> listaProdutos = new ArrayList<>();


        System.out.println("Entre com o número de produtos: ");
        int contador = sc.nextInt();

        for (int i = 1; i <= contador; i++) {
            System.out.println("Product#" + i);

            System.out.println("Importar(c/u/i)? ");
            String imp = sc.next();

            System.out.println("Insira nome do produto: ");
            String name = sc.next();

            System.out.println("Insira o preço: ");
            Double price = sc.nextDouble();

            product product = new product(name, price);

            if (imp.equalsIgnoreCase("c")){
                listaProdutos.add(new product(name, price));
            }
            else if (imp.equalsIgnoreCase("i")) {
                System.out.println("customsFee: ");
                Double customsFee = sc.nextDouble();
                ImportedProduct importedProduct = new ImportedProduct(name,price,customsFee);
                listaProdutos.add(new ImportedProduct(name,price,customsFee));
            } else if (imp.equalsIgnoreCase("u")) {
                System.out.println("Manufature date (DD/MM/YYYY) ");
                String manufactureDate = sc.next();
                UsedProduct usedProduct = new UsedProduct(name, price, manufactureDate);
                listaProdutos.add(new UsedProduct(name, price, manufactureDate));
            }
        }
        System.out.println("Price Tags: ");
        for (product produto : listaProdutos){
            System.out.println(produto.priceTag());
        }
    }
}
