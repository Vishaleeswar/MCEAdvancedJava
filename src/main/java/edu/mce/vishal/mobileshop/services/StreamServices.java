package edu.mce.vishal.mobileshop.services;

import edu.mce.vishal.mobileshop.models.Mobile;
import edu.mce.vishal.mobileshop.repositories.MobileRepository;
import edu.mce.vishal.mobileshop.utils.BrandFilter;
import edu.mce.vishal.mobileshop.utils.PriceFilter;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
        mobiles = repo.readMobiles();
    }
    public void showAllMobiles(){
        for(int index = 0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));
    }
    public void filterMobilesByBrand(){
        String brand;
        System.out.println("enter brand to filter:");
        brand = scan.nextLine();
        mobiles.removeIf(new BrandFilter(brand));
    }
    public void filterMobilesByPrice(){
    Double price;
    System.out.println("enter price to filter:");
        price = scan.nextDouble();scan.nextLine();
        mobiles.removeIf(new PriceFilter(price));
    }
}
