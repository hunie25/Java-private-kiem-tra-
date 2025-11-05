package Manager;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

            public static void main(String[] args) {
                ArrayList<Product> products = new ArrayList<>();

                products.add(new Product("001", "Ao khoac", "Quan ao", "DUcci", 5, 4000000, P));
                products.add(new Product("002", ));
                products.add(new Product("003",));
                products.add(new Product("004",  ));
                products.add(new Product("005", ));

                ProductServiceIpm1 productServiceIpm1 = new ProductServiceIpm1(products);

                Scanner sc = new Scanner(System.in);
                char choose;

                do {

                    System.out.println("===QUAN LY SAN PHAM===");
                    System.out.println("1. Them san pham");
                    System.out.println("2. Sua thong tin san pham");
                    System.out.println("3. Xoa san oham theo ID");
                    System.out.println("4. Tim san pham theo ten");
                    System.out.println("5. In danh sach san pham");
                    System.out.println("6. Sap xep theo gia tang dan");
                    System.out.println("7. Sap xep theo gia giam dan");
                    System.out.println("0. Thoat");

                    System.out.println("\n Chuc nang ban muon chon la: ");
                    choose = sc.next().charAt(0);

                    switch(choose){
                        case '1':

                        case '5':
                            productServiceIpm1.printProducts();
                            break;
                        case '6':
                            productServiceIpm1.sortByScoreDesc();
                            break;
                        case '7':
                            productServiceIpm1.sortByScoreAsc();
                            break;
                        case '4':
                            sc.nextLine();
                            System.out.println("Nhap ten san pham muon tim: ");
                            String name = sc.nextLine();
                            Product found = productServiceIpm1.findByName(name);
                            System.out.println(found);
                            break;
                        case '0':
                            System.exit(0);
                            break;
                    }
                } while (choose != 5);



            }
        }
    }
}
