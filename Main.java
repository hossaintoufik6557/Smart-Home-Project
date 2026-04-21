import java.util.Scanner;

abstract class Device{
    protected String name;
    protected boolean status;
    
    public Device(String name){
        this.name=name;
        this.status= false;
    }
    
    
    public void turnOn(){
        status=true;
        System.out.println(name+" is ON");
    }
    
    public void turnOff(){
        status=false;
        System.out.println(name+" is OFF");
    }
    
    abstract void Showstatus();
}


class Light extends Device{
    public Light(String name){
        super(name);
    }
    
    void Showstatus(){
        System.out.println(name+"status :"+(status? "ON":"OFF"));
    }
}

class Fan extends Device{
    private int speed;
    
    public Fan(String name){
        super(name);
        speed=0;
    }
    
    public void setSpeed(int speed){
        this.speed=speed;
        status=true;
        
        System.out.println(name+" speed set to "+speed);
        
    }
    
    void Showstatus(){
        System.out.println(name+"status :"+(status? "ON" : "OFF"));
    }
}

class AC extends Device{
    private int temp;
    
    public AC(String name){
        super(name);
        temp=23;
    }
    
    public void setTemperature(int temp){
        
        this.temp=temp;
        status=true;
        
        System.out.println(name+" Status : is ON " +"\n"+ "Temperature :"+temp+"°c");
        
    }
    
    void Showstatus(){
        System.out.println(name+" Status :"+(status? "ON":"OFF"));
    }
    
}

class smartHome extends Device{
    private boolean locked=true;
    
    public  smartHome(String name){
        super(name);
    }
    
    public void lockDoor(){
        locked=true;
        System.out.println("Door is Locked");
    }
    
    
    public void unlockDoor(){
        locked=false;
        System.out.println("Door is Unlocked");
    }
    
    void Showstatus(){
        System.out.println(name+" is "+(status? "Locked":"UnLock"));
    }
}




public class  Main{
    public static void main(String[] args){
        
        Scanner ss= new Scanner (System.in);
        
        Light light = new Light("LIGHT");
        Fan fan =new Fan("FAN");
        AC ac=new AC("AC");
        smartHome key=new smartHome("SMART DOOR");
        
        int choice;
        
        do{
            System.out.println("\n--- Smart Home ---");
            System.out.println("1. Turn ON Light");
            System.out.println("2. Turn OFF Light");
            System.out.println("3. Set Fan Speed");
            System.out.println("4. Set AC Temperature");
            System.out.println("5. Lock Door");
            System.out.println("6. Unlock Door");
            System.out.println("7. Show Status");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");


       
       choice=ss.nextInt();
       
       switch(choice){
           case 1:
               light.turnOn();
               break;
               
               
               case 2:
                   light.turnOff();
                   break;
                   
                   case 3:
                       System.out.println("Enter FAN Speed :");
                       int F=ss.nextInt();
                       fan.setSpeed(F);
                       break;
                       
                       case 4:
                       System.out.println("Enter AC Temperature :");
                       int T=ss.nextInt();
                       ac.setTemperature(T);
                       break;
                       
                       
                       case 5:
                       key.lockDoor();
                       break;
                       
                       case 6:
                        key.unlockDoor();
                        break;
                        
                        case 7:
                        light.Showstatus();
                        fan.Showstatus();
                        ac.Showstatus();
                        key.Showstatus();
                        break;
                        
                        case 8:
                            
                         System.out.println("Exiting....")   ;
                         break;
                         
                         default:
                         System.out.println("Invalid Choice ");
                         
       }
                         
                        
       }while(choice != 8);
         ss.close();
        
        
        
    
}
    }


