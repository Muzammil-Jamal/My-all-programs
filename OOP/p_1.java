package OOP;

public class p_1 {
    public static void main(String[] args) {
        countryInfo Pakistan = new countryInfo();
        Pakistan.officialName = "Islamic Republic of Pakistan";
        Pakistan.area = 960000;
        Pakistan.capitalCity = "Karachi";
        System.out.println(Pakistan.officialName);
        System.out.println(Pakistan.area*1.6);
        System.out.println(Pakistan.area);
        System.out.println(Pakistan.capitalCity);
    }
}
    class countryInfo{
        public double area;
        public long population;
        public String officialName;
        public String capitalCity;

    }

