

public class LargetUsingTernary {
    public static void main(String[] args) {
        int a = 10, b = 20, c = 30, d=-1;

        int res = a>b ? a : b;
        res = res>c ? res : c;
        res = res>d ? res : d;

        System.out.println(res);

    //    System.out.println(a<b ? b<c ? c<d ? d : c : b : a); 

    //    int res2 = a > b
    //       ? (a > c ? (a > d ? a : d)
    //                : (c > d ? c : d))
    //       : (b > c ? (b > d ? b : d)
    //                : (c > d ? c : d));

//        System.out.println(
//     a < b
//         ? (b < c
//             ? (c < d ? d : c)
//             : b)
//         : a
// );
    }
}

