public class AndOrNot {

    public static void main(String[] args){
        double temp = -30;
        boolean isSunny = true;
        if(temp <= 30 && temp >= 0 && isSunny ){
            System.out.println("The weather is good.");
            System.out.println("It is SUNNY outside!");
        }

        else if(temp <= 30 && temp >= 0 && !isSunny ){
            System.out.println("The weather is good.");
            System.out.println("It is CLOUDY outside!");
        }
        else if (temp > 30 || temp < 0) {
            System.out.println("The weather is bad.");
        }
    }
}
