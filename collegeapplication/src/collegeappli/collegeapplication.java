/**
 * 
 */
package collegeappli;

/**
 * 
 */
public class collegeapplication {

	// Student class to store student information
    static class Student {
        private String name;
        private char gender;
        private int birthYear;
        private int age;
        private String email;
        private String homeAddress;
        private int phoneNumber;
        private String courseChosen;
        private boolean hasPaidDownpayment;

        // Constructor for the student
        public Student(String name, char gender, int birthYear, int age, String email, String homeAddress, int phoneNumber) {
            this.name = name;
            this.gender = gender;
            this.birthYear = birthYear;
            this.age = age;
            this.email = email;
            this.homeAddress = homeAddress;
            this.phoneNumber = phoneNumber;
            this.courseChosen = "";
            this.hasPaidDownpayment = false;
        }

        // Setters and Getters
        public void setCourseChosen(String courseChosen) {
            this.courseChosen = courseChosen;
        }

        public void setHasPaidDownpayment(boolean hasPaidDownpayment) {
            this.hasPaidDownpayment = hasPaidDownpayment;
        }

        public String getName() {
            return name;
        }

        public char getGender() {
            return gender;
        }

        public int getBirthYear() {
            return birthYear;
        }

        public int getAge() {
            return age;
        }

        public String getEmail() {
            return email;
        }

        public String getHomeAddress() {
            return homeAddress;
        }

        public int getPhoneNumber() {
            return phoneNumber;
        }

        public String getCourseChosen() {
            return courseChosen.isEmpty() ? "Not yet chosen" : courseChosen;
        }

        public boolean getHasPaidDownpayment() {
            return hasPaidDownpayment;
        }

        // Method to display student information
        public void displayStudentInfo() {
            System.out.println("Name: " + name);
            System.out.println("Gender: " + gender);
            System.out.println("Birthday (Year): " + birthYear);
            System.out.println("Age: " + age);
            System.out.println("Email: " + email);
            System.out.println("Home Address: " + homeAddress);
            System.out.println("Phone Number: " + phoneNumber);
            System.out.println("Course Chosen: " + getCourseChosen());
            System.out.println("Has Paid Downpayment: " + (hasPaidDownpayment ? "Yes" : "No"));
        }
    }

    // Array of available courses
    static String[] courses = {
        "Computer Science",
        "Information Technology",
        "Information Systems",
        "Entertainment and Multimedia Computing"
    };

    // Array of subjects for each course
    static String[][] subjects = {
        {"Programming Languages", "Data Structures and Algorithms", "Operating Systems", "Computer Architecture", "Artificial Intelligence"}, // Computer Science
        {"Networking Fundamentals", "Database Management Systems", "Web Development", "Information Security", "Cloud Computing"}, // Information Technology
        {"Systems Analysis and Design", "Business Process Modeling", "Enterprise Resource Planning (ERP)", "IT Project Management", "Decision Support Systems"}, // Information Systems
        {"Game Development", "Multimedia Systems", "Animation Techniques", "Digital Audio and Video Production", "Virtual Reality and Augmented Reality"} // EMC
    };

    // Method to display the list of courses
    public static void displayCourses() {
        System.out.println("Available Courses:");
        for (int i = 0; i < courses.length; i++) {
            System.out.println((i + 1) + ". " + courses[i]);
        }
    }

    // Method to display the subjects for a chosen course
    public static void displaySubjects(int courseIndex) {
        System.out.println("Subjects for " + courses[courseIndex] + ":");
        for (int i = 0; i < subjects[courseIndex].length; i++) {
            System.out.println("- " + subjects[courseIndex][i]);
        }
    }

    public static void main(String[] args) {

        // Manually create a student object (this could be form data in a real web app)
        Student student = new Student("Ivan Larrazabal", 'M', 2005, 19, "ivanzkie@gmail.com", "Iligan City", 1234567890);

        // Display available courses
        displayCourses();

        // Set student's course choice
        int chosenCourseIndex = 0;  // Assume the user selects "Computer Science" (index 0)
        student.setCourseChosen(courses[chosenCourseIndex]);

        // Display subjects for the chosen course
        displaySubjects(chosenCourseIndex);

        // Set payment status
        student.setHasPaidDownpayment(true);  // Assume the student has paid

        // Display student information
        System.out.println("\nStudent Information:");
        student.displayStudentInfo();
    }
}
