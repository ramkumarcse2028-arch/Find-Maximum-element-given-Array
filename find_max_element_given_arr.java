public class find_max_element_given_arr {
    public static void main(String[] args) {
        int [] arr = { 1, 7, 4, 10, 9};
        int max = 0;
        for(int element: arr){
            if(element>max){
                max = element;
            }
        }
        System.out.println("the value of maximum element in this array is: " + max);
    }
}
