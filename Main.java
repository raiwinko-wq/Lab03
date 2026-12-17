//680610790 Raiwin Kowitwanich
public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test 1: valid patient with all 7 values
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", patient.getBMI());

        // Test 2: invalid height, weight, blood group and phone number -> default values
        Patient invalidPatient = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "Z", "abc");
        System.out.println(invalidPatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", invalidPatient.getBMI());

        // Test 3: old 5-value constructor (constructor chaining fills the new fields)
        Patient oldStylePatient = new Patient(1003, "Jane Roe", 2000, 160.0, 50.0);
        System.out.println(oldStylePatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", oldStylePatient.getBMI());

        // Test 4: default constructor
        Patient defaultPatient = new Patient();
        System.out.println(defaultPatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", defaultPatient.getBMI());

        // Test 5: getters for the new fields
        System.out.println("Blood group getter: " + patient.getBloodGroup());
        System.out.println("Phone number getter: " + patient.getPhoneNumber());
    }
}
