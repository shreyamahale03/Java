class Patient{
    
    
        String patientName;
        int patientid;
        int age;
        String disease;
        Patient(String patientName, int patientid, int age, String disease){
            this.patientName=patientName;
            this.age=age;
            this.patientid=patientid;
            this.disease=disease;

        }
        void displaydetails(){
            

         System.out.println("Patient ID: " + patientid);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        
        // Call senior citizen check
        checkSeniorCitizen();
        
        System.out.println("---------------------------");
    }

    // Method to check senior citizen
    void checkSeniorCitizen() {
        if (age >= 60) {
            System.out.println("Status: Senior Citizen");
        } else {
            System.out.println("Status: Not a Senior Citizen");
        }
    }
        
}
class HospitalRecord {
    public static void main(String args[]){
        Patient p = new Patient("Shweta",22,34,"sugar");
        p.displaydetails();
        Patient p1 = new Patient("Shradha",23,36,"BP");
        p1.displaydetails();
        Patient p2 = new Patient("Sanika",26,32,"Diabetes");
        p2.displaydetails();

    
}

    
}