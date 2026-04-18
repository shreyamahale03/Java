import java.util.*;

class Contact{
    String phone;
    String address;

    Contact(String phone, String address) {
        this.phone = phone;
        this.address = address;
    }
}
class Patient{
    int patientId;
    String name;
    int age;
    String disease;
    Contact contact;
    static int totalPatients=0;


    Patient(int patientId,String name, int age, String disease, Contact contact){
        this.patientId = patientId;
        this.name=name;
        this.age = age;
        this.disease = disease;
        this.contact =contact;
        totalPatients++;
    }

    public void display(){
    System.out.println("Patientid of patient is :"+patientId);
    System.out.println("Name of the patient is :"+name);
    System.out.println("Age of the patient is :"+ age);
    System.out.println("Disease of the patient is :"+disease);
    System.out.println("Age: " + age);
    System.out.println("Disease: " + disease);
    System.out.println("Phone: " + contact.phone);
    System.out.println("Address: " + contact.address);

    if(age>=60){
        System.out.println("Senior citizen");
    }
    else{
        System.out.println("Status - Normal");
    }
    System.out.println("------------------------");

}

}

class Hospital{
    public static void main(String[] args) {
    Scanner sc  = new Scanner(System.in);
    List<Patient>patients=new ArrayList<>();
    System.out.print("Enter number of patients: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println("Enter the patienId"+(i+1));
            int patienId=sc.nextInt();

            System.out.println("Enter the patient name"+(i+1));
            String name =sc.next();

            System.out.println("Enter the age"+(i+1));
            int age= sc.nextInt();

            System.out.println("Enter the phone no."+(i+1));
            String phone =sc.next();

            System.err.println("Enter the disease of the patient"+(i+1));
            String disease = sc.next();

            System.out.println("Enter the address "+(i+1));
            String address =sc.next();
            sc.nextLine();



            Contact cd =new Contact(phone, address);
            Patient patient =new Patient(patienId, name, age, disease, cd);
            patients.add(patient);
        }
        System.out.println("-----------------Patient Details--------------");
        for(Patient p:patients){
            p.display();
        }
        sc.close();

        
    }
    
    
}
