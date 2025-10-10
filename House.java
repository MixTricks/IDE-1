public class House {
    //create our instance vars
    String address; //stores the address of the house
    double price; //Stores the estimated or actual price of house
    double downPayment; //Stores the initial down payment
    double mortgageRate; //Stores the annual mortgage

    //create our constructor(s)
    public House(String address, double price) {
        this.address = address;
        this.price = price;
        this.downPayment = 0.0;
        this.mortgageRate = 0.0;
    }

    public House(String address, double price, double downPayment, double mortgageRate) {
        this.address = address;
        this.price = price;
        this.downPayment = downPayment;
        this.mortgageRate = mortgageRate;
    }
    //create our getters and setters
    public String getAddress() {
        return address;
    }//end getAddress

    public double getPrice() {
        return price;
    }//end getPrice

    public double getDownPayment() {
        return downPayment;
    }//end getDownPayment

    public double getMortgageRate() {
        return mortgageRate;
    }//end getMortgageRate

    //create the display method
    private void setAddress(String address) {
        this.address = address;
    }//end setAddress

    void setPrice(double price) {
        this.price = price;
    }//end setPrice

    void setDownPayment(double downPayment) {
        this.downPayment = downPayment;
    }//end setDownPayment

    void setMortgageRate(double mortgageRate) {
        this.mortgageRate = mortgageRate;
    }//end setMortgageRate


    //create the "helper" methods. Took a picture for this instead of finding it out on my own.
    public double calculateMortgagePayment() { //Calculates the total mortgage payment
        double mortgagePayment;
        double principal;
        double monthlyRate;

        principal = price - downPayment;
        monthlyRate = mortgageRate/100/12;
        mortgagePayment = (principal * monthlyRate) / (1.0 - Math.pow((1 + monthlyRate),-360.0));

        return mortgagePayment;
    }

    public double calculateTotalCost() { //calculates the total cost
        double totalCost;
        double monthlyPayment;

        monthlyPayment = calculateMortgagePayment();

        totalCost = (monthlyPayment * 360) + downPayment;

        return totalCost;
        //Figured this one out on my own BUT did use the photo you allowed us to take to clean this one up fully.
    }

    //display the house
    public void displayHouse() {
        if (downPayment == 0.0) {//If it doesn't have a down payment.
            System.out.println("Address: " + address);
            System.out.println("Price: " + price);
            System.out.println("Down Payment: N/A");
            System.out.println("Mortgage Rate: N/A");
            System.out.println("Monthly Mortgage Payment: N/A");
            System.out.println("Total Cost of House (including interest): N/A");
            System.out.println("-----------------------\n");//spacer to make it look nicer
        } else if (mortgageRate == 0.0) { //if it doesn't have a mortgage rate
            System.out.println("Address: " + address);
            System.out.println("Price: " + price);
            System.out.println("Down Payment: N/A");
            System.out.println("Mortgage Rate: N/A");
            System.out.println("Monthly Mortgage Payment: N/A");
            System.out.println("Total Cost of House (including interest): N/A");
            System.out.println("-----------------------\n");//spacer to make it look nicer
        } else { // all details
            System.out.println("Address: " + address);
            System.out.println("Price: " + price);
            System.out.println("Down payment: " + downPayment);
            System.out.println("Mortgage rate: " + mortgageRate);
            System.out.println("Monthly Mortgage Payment: " + calculateMortgagePayment());
            System.out.println("Total Cost of House (including interest): " + calculateTotalCost());
            System.out.println("-----------------------\n"); //spacer to make it look nicer
        }//ends the if else
    }//ends displayHouse
}// ends our house class
