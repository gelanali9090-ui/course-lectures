package Array;

import java.util.Scanner;

public class Arrayss {
    Scanner scanner =new Scanner(System.in);

    public void Traversal(int []a){
        for(int i=0;i<a.length;i++)
            System.out.println("Index["+i+"]="+a[i]);
    }


    public void reverseTraversal(int []a){
        for(int i=a.length-1;i>= 0;i--)
            System.out.println("Index["+i+"]="+a[i]);
    }

    public void input(int []a){
        System.out.println("Enter "+a.length+" elements:");
        for(int i=0; i<a.length;i++){
            a[i]=scanner.nextInt();
        }
    }

    public void update(int []a, int index, int nvalue){
        if(index<0 || index>=a.length)
            System.out.println("Index not found");
        else
            a[index]=nvalue;
    }
    public void delete(int []a, int index){
        if(index<0 || index>=a.length)
            System.out.println("Index not found");
        else
            a[index]=0;
    }

    public int LinearSearch(int []a ,int svalue){
        for(int i=0; i<a.length;i++) {
            if(svalue==a[i])
                return i;
        }
       return -1;
    }



// a={3,7,8,9,13,22}  f=0  l=5   s=13
    public int binarySearch(int []a, int findex, int lindex,int svalue){
        while (findex<=lindex) {
            int mid = (findex + lindex) / 2;  //4
            if (svalue == a[mid])
                return mid;
            if (svalue > a[mid])
                findex = mid + 1;  //3
            if (svalue < a[mid])
                lindex = mid - 1;
        }
        return -1;

    }
    //a={1,5,6,8,-765544444};     d=3     i=3
    public void shift_left_delete(int []a, int index){
        if(index<0 || index>=a.length){
            System.out.println("Index not found");
            return;}
        for(int i=index; i<a.length-1; i++){
            a[i]=a[i+1];
        }
        a[a.length-1]=Integer.MIN_VALUE;
    }




package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        Arrayss arr =new Arrayss();
        int []numbers={1,2,13,4,5,8,6,3,15};
        arr.shift_left_delete(numbers,2);
//        Arrays.sort(numbers);
        arr.Traversal(numbers);

       // int result= arr.LinearSearch(numbers,9);
//        int result= arr.binarySearch(numbers,0,numbers.length-1,13);
//
//        if(result!=-1)
//        System.out.println("value found at index:"+result);
//        else
//            System.out.println("value not found ! ");




//        int []num=new int[8];
//       arr.input(num);
//      arr.Traversal(num);
//        arr.reverseTraversal(num);
//
//        arr.delete(numbers,8);
      //  arr.update(numbers,8,22);

      //  arr.reverseTraversal(numbers);


        //int []num=new int[5];
       // System.out.println(Arrays.toString(numbers));

    }










