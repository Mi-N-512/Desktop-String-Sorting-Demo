/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.stringsort_la3;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class StringSort_LA3 {

    public static void main(String[] args) {
        String input = "";
        for (int i = 0; i < 15; i++) {
            input = JOptionPane.showInputDialog("Enter name");
        }
        String[] arrSize = new String[15];
        String[] arr = {"nr", "eu", "ns", "qq", "uq", "ia", "www", "aaow", "zee", "eez", "fis", "rids", "wie", "diamd", "dwfa"};
        Arrays.sort(arr);
        for (int i = 0; i < 15; i++) {
           System.out.println(arr[i]);
           
        }
       
    }
}
