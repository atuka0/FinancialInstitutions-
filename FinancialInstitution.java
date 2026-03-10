public class FinancialInstitution {

    private String name;
    private String location;
    private static int totalInstitutions = 0;

    static {
        System.out.println("FinancialInstitution class loaded. ");
    }

    public FinancialInstitution(String name, String location) {
        this.name = name;
        this.location = location;
        totalInstitutions++;
    }

    public static int getTotalInstitutions() {
        return totalInstitutions;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void setTotalInstitutions(int totalInstitutions) {
        FinancialInstitution.totalInstitutions = totalInstitutions;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
