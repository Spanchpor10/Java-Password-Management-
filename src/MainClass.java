import java.util.*;
import java.io.*;
import java.lang.*;


class AccessDetails{
    Scanner sc=new Scanner(System.in);
    int op1;
    String SiteUsername;
    String SitePassword;
    String SiteName;
    String Mastername;
    String SiteId;


    void GetOptions(String master){
        Mastername=master;
        System.out.println("\nWelcome "+master+"!");

        while(op1 != 5)
        {
            System.out.println(Mastername+"'s Dashboard");
            System.out.println("\n1.Add New Record");
            System.out.println("2.Show Records");
            System.out.println("3.Edit Record");
            System.out.println("4.Delete Record");
            System.out.println("5.Logout");
            System.out.println("Enter Your Choice:");
            op1=sc.nextInt();
            switch(op1)
            {
                case 1:
                    AddRecord();
                    break;

                case 2:
                    ShowRecord();
                    break;

                case 3:
                    EditRecord();
                    break;

                case 4:
                    DeleteRecord();
                    break;

                case 5:
                    Logout();
                    break;

                default:
                    System.out.println("Enter valid number!");
                    break;
            }
        }
    }


    void AddRecord(){

        System.out.println("Enter SiteID:");
        SiteId=sc.next();
        System.out.println("Enter SiteName:");
        SiteName=sc.next();
        System.out.println("Enter SiteUsername:");
        SiteUsername=sc.next();
        System.out.println("Enter SitePassword:");
        SitePassword=sc.next();

        try{
            FileWriter fwriter=new FileWriter(Mastername+".txt",true);
            BufferedWriter bwriter=new BufferedWriter(fwriter);
            bwriter.write(SiteId+" "+SiteName+" "+SiteUsername+" "+SitePassword+"\n");
            bwriter.close();
        }
        catch(IOException e){
            System.out.println("An error has occured");
        }
    }


    void ShowRecord(){

        System.out.println("\t____________________________________________________________________________");
        System.out.println("\t| SiteId |       SiteName       |       UserName       |       Password     |");
        System.out.println("\t|________|______________________|______________________|____________________|");

        File file=new File(Mastername+".txt");
        try{
            Scanner rf=new Scanner(file);
            while (rf.hasNextLine()){
                String str = rf.nextLine();
                String arr[]=str.split(" ");

                System.out.println("\t|   "+arr[0]+"   |       "+arr[1]+"         |       "+arr[2]+"        |      "+arr[3]+"       |");

            }

            System.out.println("\t|________|______________________|______________________|____________________|");
            System.out.println("Hey "+Mastername+" what's next?\n");
        }

        catch(FileNotFoundException e){
            System.out.println("Empty file!");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("INvalid!");
        }

    }


    void EditRecord(){

        File file = new File(Mastername+".txt");

        Scanner adm2 = null;
        try {
            adm2 = new Scanner(file);
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        int i =0;
        String [] temparr = new String[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Current SiteID:");
        String cid=sc.next();
        System.out.println("Enter new SiteID:");
        String newid=sc.next();
        System.out.println("Enter new sitename:");
        String newsitename=sc.next();
        System.out.println("Enter new Username:");
        String newusername=sc.next();
        System.out.println("Enter new Password:");
        String newpassword=sc.next();
        while (adm2.hasNextLine()) {
            String line = adm2.nextLine();
            String[] arr = line.split(" ",15);
            if(arr[0].equals(cid)){
                temparr[i]=newid+" "+newsitename+" "+newusername+" "+newpassword;
            }
            else {
                temparr[i] = line;
            }
            i++;
        }
        File nwFile = new File(Mastername+".txt");
        try {
            new FileWriter(Mastername+".txt", false).close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            for (int j =0;j< temparr.length;j++) {
                if (temparr[j]!= null) {
                    FileWriter fileWriter = new FileWriter(nwFile, true);

                    fileWriter.write(temparr[j]+"\n" );
                    fileWriter.close();
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }



    void DeleteRecord(){
        File file = new File(Mastername+".txt");

        Scanner adm2 = null;
        try {
            adm2 = new Scanner(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        int i =0;
        String [] temparr = new String[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter SiteId to delete:");
        String cid=sc.next();

        while (adm2.hasNextLine()) {
            String line = adm2.nextLine();
            String[] arr = line.split(" ",15);
            if(arr[0].equals(cid)){
                temparr[i]=null;
            }
            else {
                temparr[i] = line;
            }
            i++;
        }
        File nwFile = new File(Mastername+".txt");
        try {
            new FileWriter(Mastername+".txt", false).close();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            for (int j =0;j< temparr.length;j++) {
                if (temparr[j]!= null) {
                    FileWriter fileWriter = new FileWriter(nwFile, true);

                    fileWriter.write(temparr[j]+"\n" );
                    fileWriter.close();
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }


    void Logout(){

        System.out.println("See ya "+Mastername+" !\n");
    }
}




class ManageUser{

    void CreateUserFile(String User){
        String username=User;
        String filename=(username+".txt");
        try{
            File file = new File(filename);
            if (file.createNewFile()) {
                System.out.println("\nFile created: "
                        + file.getName());
            }
            else {
                System.out.println("File already exists.");
            }
        }
        catch(IOException e){
            System.out.println("An error has occured");
        }

    }


    void AddUsertoFile(String u,String p){
        String username=u;
        String password=p;
        try{
            FileWriter fwriter=new FileWriter("User_Details.txt",true);
            BufferedWriter bwriter=new BufferedWriter(fwriter);
            bwriter.write(username+" "+password+"\n");
            bwriter.close();
        }
        catch(IOException e){
            System.out.println("An error has occured");
        }
        System.out.println("\nUser Added successfully!");
    }


    void AddNewUser()  {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter your Username to add: \n");
        String NUserName=sc.nextLine();
        System.out.println("Enter your password: \n");
        String NPassWord=sc.nextLine();
        try{
            File file = new File("User_details.txt");
            if (file.createNewFile()) {
                System.out.println("\nFile created: "
                        + file.getName());
            }
            else {
                System.out.println("File already exists.");
            }
        }
        catch(IOException e){
            System.out.println("An error has occured");
        }

        AddUsertoFile(NUserName, NPassWord);
        CreateUserFile(NUserName);

    }


    void AuthenticateUser(){
        Scanner sc=new Scanner(System.in);
        AccessDetails details=new AccessDetails();
        System.out.println("Enter Your Username: \n");
        String EUserName=sc.nextLine();
        try{
            File file=new File("User_Details.txt");

            Scanner rf=new Scanner(file);
            while (rf.hasNextLine()){
                String str = rf.nextLine();
                String arr[]=str.split(" ");
                String name=arr[0].toString();
                String password=arr[1].toString();
                if(EUserName.equals(name)){
                    System.out.println("Enter your password: \n");
                    String EPassWord=sc.nextLine();
                    if(EPassWord.equals(password))
                    {
                        details.GetOptions(EUserName);
                    }
                    else{
                        System.out.println("Password doesn't match!! please relogin\n\n");
                        break;
                    }
                }

       /*  else{
             System.out.println("User not found Please create new user!");
             break;
         }*/
            }
        }
        catch(FileNotFoundException e){
            System.out.println("File not found!");
        }
    }

}

public class MainClass{
    public static void main(String args[]){
        ManageUser m=new ManageUser();
        Scanner sc=new Scanner(System.in);
        int a = 0;

        while(a!=3){
            try{
                System.out.print("Welcome to Password Manager! \n1.Add New User\n2.Login with existing account\n3.Exit\n");
                System.out.println("Enter your Choice:\n");
                a= sc.nextInt();

                switch(a)
                {
                    case 1:
                        m.AddNewUser();
                        break;
                    case 2:
                        m.AuthenticateUser();
                        break;
                    case 3:
                        System.out.println("See ya!");
                        break;
                    default:
                        System.out.println("Wrong choice!! Please enter right number!\n");
                        break;
                }

            }
            catch(InputMismatchException e){
                System.out.println("Please Enter Numbers only!! :)");
            }
        }
    }
}
