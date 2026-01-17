import java.util.*;

public class GarageService {
    private Map<String , Customer> customerMap;
    private List<Service> availableServices;
    public void loadServices(){
        availableServices.add(new Service("Car wash",500));
        availableServices.add(new Service("Engine Oil",700));
        availableServices.add(new Service("Wheel Alignment",500));
        availableServices.add(new Service("Tyre replacement",500));
        availableServices.add(new Service("Puncture",150));
        availableServices.add(new Service("Polish",400));
    }

    public GarageService() {
        this.customerMap = new HashMap<>();
        this.availableServices = new ArrayList<>();
        loadServices();
    }
    public void addCustomer(String customerName , String phoneNo,String carNumber, String Model){
        Car car = new Car(carNumber,Model);
        Customer customer=new Customer(customerName,phoneNo,car);
        customerMap.put(carNumber,customer);
        System.out.println("Customer added successfully .");

    }
    public void serviceOffering(){
        System.out.println("------Available Services------");
        for(int i=0;i<availableServices.size();i++){
            System.out.println((i+1)+". "+availableServices.get(i).getServiceName() +
                    " : ₹"+availableServices.get(i).getPrice());
        }
    }
    public void createInvoice(String carNumber){
        if(!customerMap.containsKey(carNumber)){
            System.out.println("No car found with the car number :"+carNumber);
            return;
        }
        Scanner sc=new Scanner(System.in);
        Customer customer=customerMap.get(carNumber);
        Invoice invoice =new Invoice(customer);


        while(true){
            System.out.println("Enter service number to add in invoice (or 0 to finish)");
            int choice= sc.nextInt();
            if(choice==0)break;
            if(choice>0 && choice<=availableServices.size()){
                invoice.addService(availableServices.get(choice-1));
                System.out.println("Service added !");
            }
            else System.out.println("Invalid choice");


        }
        invoice.printInvoice();

    }
}
