// class arrays {

//     public static String[] HammingCodes(String[] arr) {
//         int n = arr.length;

//         int power = 1;   // 2^0 = 1
//         int hCount = 1;  // for h1, h2, h3...

//         while (power <= n) {
//             // Convert to 0-based index
//             arr[power - 1] = "h" + hCount;

//             hCount++;
//             power = power * 2; // next power of 2
//         }

//         return arr;
//     }

//     public static void main(String[] args) {
//         String[] input = {"d", "d", "d", "d", "d", "d", "d", "d", "d", "d", "d", "d", "d", "d", "d", "d"};

//         String[] result = HammingCodes(input);

//         for (String s : result) {
//             System.out.print(s + " ");
//         }
//     }
// }
class BSCS_A_MOR_OOP
{
    public static void main (String[] args)
    {

        System.out.println("--Before object----------------");
        countryInfo Pakistan = new countryInfo("Islamic Republic of Pakistan","Islamabad", 9999);
        System.out.println("--After Object----------------");

        // Pakistan.officialName = "Islamic Republic of Pakistan";
        // Pakistan.area = 960000;
        // Pakistan.capitalCity = "Islambad";
        Pakistan.popluation = Pakistan.popluation * 100;


        System.out.println(Pakistan.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(Pakistan.popluation);
        System.out.println(Pakistan.capitalCity);
        System.out.println(Pakistan.showArea());

        countryInfo India = new countryInfo();

        System.out.println(India.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(India.popluation);
        System.out.println(India.capitalCity);
        System.out.println(India.showArea());

        countryInfo c3 = new countryInfo("Iran");

        System.out.println(c3.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(c3.popluation);
        System.out.println(c3.capitalCity);
        System.out.println(c3.showArea());
       

        countryInfo c4 = new countryInfo("Afgnanistan","Kabul");

        System.out.println(c3.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(c3.popluation);
        System.out.println(c3.capitalCity);
        System.out.println(c3.showArea());


        countryInfo c5 = new countryInfo("China","Shinghai");

        System.out.println(c5.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(c5.popluation);
        System.out.println(c5.capitalCity);
        System.out.println(c5.showArea());


        countryInfo c6 = new countryInfo("USA",55555);

        System.out.println(c6.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(c6.popluation);
        System.out.println(c6.capitalCity);
        System.out.println(c6.showArea());

        countryInfo c7 = new countryInfo("55555", "ABCXYZ");

        System.out.println(c7.officialName);
        // System.out.println(Pakistan.area*1.6);
        System.out.println(c7.popluation);
        System.out.println(c7.capitalCity);
        System.out.println(c7.showArea());


    }
}

class countryInfo
{
        private double area=960000;
        public long popluation= -1 ;
        public String officialName = "Nothing";
        public String capitalCity = "Unknown";

        public countryInfo()
        {
            System.out.println("Default Constructor of countryInfo is being executed now");
        }

        public countryInfo(String n)
        {
            capitalCity = n;
            System.out.println("Default Constructor of countryInfo is being executed now");
        }

        public countryInfo(String n, String c)
        {
            officialName = n;
            capitalCity = c;
            System.out.println("Constructor with n and c of countryInfo is being executed now");
        }

        public countryInfo(String n, long p)
        {
            officialName = n;
            popluation = p;
            // capitalCity = c;
            System.out.println("Constructor witn n and p of countryInfo is being executed now");
        }

        public countryInfo(String n, String c, long p)
        {
            officialName = n;
            capitalCity = c;
            popluation = p;
            System.out.println("Constructor of countryInfo is being executed now");
        }

        double showArea()
        {
            double areaInKm = area * 1.6;
            return (areaInKm)  ;
        }

}

        // Random a = new Random(1);

        // int rNum = a.nextInt(0,60);
        // System.out.println(rNum);
        // System.out.println(a.nextDouble());
        // System.out.println(a.nextDouble());
        // System.out.println(a.nextDouble());
        // System.out.println(a.nextDouble());