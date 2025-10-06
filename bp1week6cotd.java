import java.util.Scanner;
public class bp1week6cotd 
{

    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        String username, password;
        username = "";
        password = ""; 
        
        while (!username.equals("bapro") && !password.equals("terserahdeh")) 
        {
            System.out.print("masukkan username: ");
            username = input.nextLine();
            System.out.print("masukkan password: ");
            password = input.nextLine();
            
            if (username.equals("bapro") && password.equals("terserahdeh")) 
            {
                System.out.println("login successful");
                System.out.println("1. espresso");
                System.out.println("2. americano");
                System.out.println("3. caffe latte");
                System.out.println("4. cappucino");
                System.out.println("pilih menu apa:");
                String menu = input.nextLine();
        
                switch (menu) 
                {
                case "1": 
                System.out.println("espresso");
                
                break;
                case "2": 
                System.out.println("americano");
                
                break;
                case "3": 
                System.out.println("caffe latte");
                
                break;
                case "4": 
                System.out.println("cappucino");
                
                break;
        
                default:
                System.out.println("menu tidak tersedia");
                
                break;
                }
            }
            if (!username.equals("bapro")) 
            {
                System.out.println("username tidak terdaftar");
                System.out.println("*****************************************");
            }
     
            else if (username.equals("bapro") && !password.equals("terserahdeh")) 
            {
                if (!password.equals("terserahdeh")) 
                {
                    int i=0;
                    while (!password.equals("terserahdeh") && i<2) 
                    { 
                        i++;                         
                        System.out.println("password salah ke-"+i);
                        System.out.println("*****************************************");
                        System.out.print("masukkan password: ");
                        password = input.nextLine();
                    }
                        if (password.equals("terserahdeh")) 
                        {
                            System.out.println("login successful");
                            System.out.println("1. espresso");
                            System.out.println("2. americano");
                            System.out.println("3. caffe latte");
                            System.out.println("4. cappucino"); 
                            System.out.println("pilih menu apa:");
                            String menu = input.nextLine();
                    
                            switch (menu) 
                            {
                            case "1": 
                            System.out.println("espresso");
                            
                            break;
                            case "2": 
                            System.out.println("americano");
                            
                            break;
                            case "3": 
                            System.out.println("caffe latte");
                            
                            break;
                            case "4": 
                            System.out.println("cappucino");
                            
                            
                            break;
                    
                            default:
                            System.out.println("menu tidak tersedia");
                            break;
                            }
                        }
                            else
                                System.out.println("akun anda diblokir"); 
                            input.close();
                } 
            }
        }
    }
}
    
