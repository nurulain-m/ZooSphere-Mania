public class Order {
    private String name;
    private String zone;
    private int adultQty;
    private int seniorQty;
    private int kidsQty;
    private int foreignerQty;
    private String addition;
    private double totalPrice;

    public Order(String name, String zone, int adultQty, int seniorQty, int kidsQty, int foreigner, String addition, double totalPrice) {
        this.name = name;
        this.zone = zone;
        this.foreignerQty = foreigner;
        this.adultQty = adultQty;
        this.seniorQty = seniorQty;
        this.kidsQty = kidsQty;
        this.addition = addition;
        this.totalPrice = totalPrice;
    }

    // Getters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getZone(){
        return zone;
    }
    public int getAdultQty() {
        return adultQty;
    }
    public int getSeniorQty() {
        return seniorQty;
    }
    public int getKidsQty() {
        return kidsQty;
    }
    public int getforeignerQty() {
        return foreignerQty;
    }
    public String getAddition() {
        return addition;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
}