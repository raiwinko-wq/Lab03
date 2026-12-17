//680610790 Raiwin Kowitwanit
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group: A, B, AB or O (optional + or -)
    private String phoneNumber; // patient's phone number (digits and dashes)

    // Validation approach: invalid values are replaced with default values
    //   name:        1-30 characters,           default "Unknown"
    //   birthYear:   1900-2026,                 default 2000
    //   height:      30-300 cm,                 default 160.0
    //   weight:      0.5-500 kg,                default 60.0
    //   bloodGroup:  A, B, AB, O (+/- allowed), default "Unknown"
    //   phoneNumber: digits and dashes only,    default "Unknown"

    // Main constructor: every other constructor chains to this one
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;

        if (isValidName(name)) {
            this.name = name.trim();
        } else {
            this.name = "Unknown";
        }

        if (birthYear >= 1900 && birthYear <= 2026) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000;
        }

        if (height >= 30 && height <= 300) {
            this.height = height;
        } else {
            this.height = 160.0;
        }

        if (weight >= 0.5 && weight <= 500) {
            this.weight = weight;
        } else {
            this.weight = 60.0;
        }

        if (isValidBloodGroup(bloodGroup)) {
            this.bloodGroup = bloodGroup.trim().toUpperCase();
        } else {
            this.bloodGroup = "Unknown";
        }

        if (isValidPhoneNumber(phoneNumber)) {
            this.phoneNumber = phoneNumber.trim();
        } else {
            this.phoneNumber = "Unknown";
        }
    }

    // Constructor from Lab03: no blood group and phone number yet
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor: all fields use default values
    public Patient() {
        this(0, "Unknown", 2000, 160.0, 60.0);
    }

    // ---------- Validation helpers ----------

    // Name must not be empty and must have at most 30 characters
    private boolean isValidName(String name) {
        return name != null
                && !name.trim().isEmpty()
                && name.trim().length() <= 30;
    }

    // Blood group must be A, B, AB or O, optionally followed by + or -
    private boolean isValidBloodGroup(String bloodGroup) {
        return bloodGroup != null
                && bloodGroup.trim().toUpperCase().matches("(A|B|AB|O)[+-]?");
    }

    // Phone number must contain only digits and dashes (7-15 characters)
    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null
                && phoneNumber.trim().matches("[0-9-]{7,15}");
    }

    // ---------- Getters ----------

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    // ---------- Utility methods ----------

    // Returns the age, or -1 if currentYear is before the birth year
    public int getAge(int currentYear) {
        if (currentYear < this.birthYear) {
            return -1;
        }
        return currentYear - this.birthYear;
    }

    // BMI = weight (kg) / (height (m))^2, height is stored in cm so divide by 100 first
    public double getBMI() {
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }
}
