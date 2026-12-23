//Function overloading never depends on the return type of an Function
//Function Overloading depends only either on the number of parameters or type of parameter, it never depends on the return type of a function

//This example is about Function Overloading using Parameters
import java.util.*;
import java.util.Scanner;

public class FunctionOverloadingUsingDataTypes{

  //function to calculate sum in integer format
  public static int sum(int a, int b){
    return a+b;
  }
  
  //function to calculate sum in float format
  public static float sum(float a, float b){
    return a+b;
  }
  
  public static void main(String[] args){
    System.out.println(sum(1, 2)); //3
    System.out.println(sum(2, 4)); //6
  }
}  
