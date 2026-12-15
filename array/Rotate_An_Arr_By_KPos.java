package com.array;

import java.util.Arrays;

// Rotate an array by k positions

// array = [ 1,2,3,4,5,6]
// k = 2;


public class Rotate_An_Arr_By_KPos {
public void rotateclockwise(int[] arr, int k) {
        
        if(k == 0 || arr.length == 0)
        {
            return ;
            
        }
        
        int n=arr.length;
        
        int temp=arr[n-1];
        for(int i=n-1;i>0;i--)
        {
            arr[i]=arr[i-1];
        }
        
        arr[0]=temp;
        
        rotateclockwise(arr,k-1);
    }

	public static void main(String[] args) 
	{
            int [] arr = {1,2,3,4,5,6};
            int k = 2;
            
            System.out.println("Elements in an array :"+Arrays.toString(arr));
            Rotate_An_Arr_By_KPos obj=new Rotate_An_Arr_By_KPos();
            
            obj.rotateclockwise(arr,k);
            
            for(int num:arr)
            {
               System.out.print(num + " ");
            }
	}
}
