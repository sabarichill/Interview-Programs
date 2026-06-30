// Type 1 --->

// public class prog34{
//     public static void main(String[] args) {

//         int num = 25;
//         int square = num * num;

//         if(String.valueOf(square).endsWith(String.valueOf(num))){
//             System.out.println("Automorphic");
//         } else {
//             System.out.println("Not Automorphic");
//         }
//     }
// }

// Type 2 --->

public class prog34{
    public static void main(String[] args) {
        int num = 625;
        int square = num * num;
        int temp1=num,temp2=square;
        int count=0;

        while(temp1>0){
            temp1=temp1/10;
            count++;
        }
        
        int res=0;
        int place = 1;

        System.out.println("Actual Number : "+num);
        System.out.println("Square Root value : "+square);

        for(int i=0;i<count;i++){
            int digit=temp2%10;
            res+=digit*place;
            temp2=temp2/10;
            place*=10;
        }

        System.out.println(res);
        if(res==num){
            System.out.println("Automorphic");
        }else{
            System.out.println("Not Automorphic");
        }
    }
}

// // program to check if a number is automorphic or not