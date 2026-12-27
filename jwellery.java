import java.util.Scanner;

class jwellery
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int choice, item, quantity;
        int price = 0;
        int total = 0;
        int bill = 0;
        int cont = 1;

        System.out.println(" WELCOME TO PRACHI JEWELLERY SHOP ");

        while(cont == 1)
        {
            System.out.println(" MAIN MENU ");
            System.out.println("1. Gold Jewellery");
            System.out.println("2. Diamond Jewellery");
            System.out.println("3. Platinum Jewellery");
            System.out.println("4. Silver Jewellery");
            System.out.println("5. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            if(choice == 5)
            {
                break;
            }

            switch(choice)
            {
                case 1:
                    System.out.println(" GOLD COLLECTION ");
                    System.out.println("1. Gold Ring - Rs.15000");
                    System.out.println("2. Gold Necklace - Rs.50000");
                    System.out.println("3. Gold Bangles - Rs.35000");
                    System.out.println("4. Gold Earrings - Rs.12000");
                    System.out.println("5. Gold Mangalsutra - Rs.25000");
                    break;

                case 2:
                    System.out.println(" DIAMOND COLLECTION ");
                    System.out.println("1. Diamond Ring - Rs.45000");
                    System.out.println("2. Diamond Necklace - Rs.150000");
                    System.out.println("3. Diamond Earrings - Rs.65000");
                    System.out.println("4. Diamond Bracelet - Rs.85000");
                    System.out.println("5. Diamond Pendant - Rs.35000");
                    break;

                case 3:
                    System.out.println(" PLATINUM COLLECTION ");
                    System.out.println("1. Platinum Ring - Rs.30000");
                    System.out.println("2. Platinum Chain - Rs.55000");
                    System.out.println("3. Platinum Bracelet - Rs.40000");
                    System.out.println("4. Platinum Earrings - Rs.25000");
                    break;

                case 4:
                    System.out.println(" SILVER COLLECTION ");
                    System.out.println("1. Silver Anklets - Rs.3000");
                    System.out.println("2. Silver Payal - Rs.2500");
                    System.out.println("3. Silver Chain - Rs.4000");
                    System.out.println("4. Silver Ring - Rs.1500");
                    System.out.println("5. Silver Earrings - Rs.2000");
                    break;

                default:
                    System.out.println("Invalid Category!");
                    continue;
            }

            System.out.println("Enter your jewellery choice:");
            item = sc.nextInt();

            price = 0;

            switch(choice)
            {
                case 1:
                    switch(item)
                    {
                        case 1: price = 15000; break;
                        case 2: price = 50000; break;
                        case 3: price = 35000; break;
                        case 4: price = 12000; break;
                        case 5: price = 25000; break;
                    }
                    break;

                case 2:
                    switch(item)
                    {
                        case 1: price = 45000; break;
                        case 2: price = 150000; break;
                        case 3: price = 65000; break;
                        case 4: price = 85000; break;
                        case 5: price = 35000; break;
                    }
                    break;

                case 3:
                    switch(item)
                    {
                        case 1: price = 30000; break;
                        case 2: price = 55000; break;
                        case 3: price = 40000; break;
                        case 4: price = 25000; break;
                    }
                    break;

                case 4:
                    switch(item)
                    {
                        case 1: price = 3000; break;
                        case 2: price = 2500; break;
                        case 3: price = 4000; break;
                        case 4: price = 1500; break;
                        case 5: price = 2000; break;
                    }
                    break;
            }

            if(price == 0)
            {
                System.out.println("Invalid Jewellery Choice!");
                continue;
            }

            System.out.println("Enter quantity:");
            quantity = sc.nextInt();

            if(quantity <= 0)
            {
                System.out.println("Invalid Quantity!");
                continue;
            }

            total = price * quantity;
            bill = bill + total;

            System.out.println(" ITEM BILL ");
            System.out.println("Price = Rs." + price);
            System.out.println("Quantity = " + quantity);
            System.out.println("Total = Rs." + total);

            System.out.println("\nDo you want to continue shopping?");
            System.out.println("1. Yes");
            System.out.println("0. No");
            cont = sc.nextInt();
        }

        System.out.println("FINAL BILL");
      
        System.out.println("Total Amount = Rs." + bill);
        System.out.println("Thank You For Shopping!");
        System.out.println("Visit Again!");
        

        sc.close();
    }
}
