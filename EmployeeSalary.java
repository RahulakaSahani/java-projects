public class EmployeeSalary {
    public static final double HRA_PERCENTAGE =  0.30;
    public static void main(String[] args) {
        String employeeName = "Rahul Kumar";

        double basicSalary = 45000.50;
        double hra = basicSalary * HRA_PERCENTAGE;
        int yearsOfExperience = 5;
        boolean isPermanent = false;
        String employmentType  = isPermanent ? "Parmanent":"Contract";

        double totalSalary = basicSalary + HRA_PERCENTAGE;
        System.out.println("Name: " + employeeName);
        System.out.printf("Basic Salary: ₹%.2f%n", basicSalary);
        System.out.println("Years of Experience: " + yearsOfExperience);
        System.out.println("Employee Type: " + employmentType);
        System.out.printf("HRA (%.0f%%): ₹%.2f%n", HRA_PERCENTAGE*100, hra);
        System.out.printf("Total Salary: ₹%.2f%n" , totalSalary);

        System.out.println("=".repeat(40));


    }
}
