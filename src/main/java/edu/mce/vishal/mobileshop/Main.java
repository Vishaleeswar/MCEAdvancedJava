package edu.mce.vishal.mobileshop;

import edu.mce.vishal.mobileshop.models.Mobile;
import edu.mce.vishal.mobileshop.services.MobileService;
import edu.mce.vishal.mobileshop.services.StreamServices;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        /*
      MobileService service = new MobileService();
      Scanner scan = new Scanner(System.in);
      int choice = 0;
      while(choice != 6) {
          System.out.println("1.Create, 2.Read All, 3.Update, 4.Delete, 5.Read One, 6.Exit. Enter your Choice:");
          choice = scan.nextInt();scan.nextLine();
          switch(choice) {
              case 1: service.createMobile();break;
              case 2: service.readMobiles();break;
              case 3: service.updateMobile();break;
              case 4: service.deleteMobile();break;
              case 5: service.readMobile();break;
              default:
                  choice = 6;
          }
      }
      System.out.println("program ends");

         */
        StreamServices ss = new StreamServices();
        ss.filterMobilesByBrand();
        ss.filterMobilesByPrice();
        ss.showAllMobiles();
    }
}