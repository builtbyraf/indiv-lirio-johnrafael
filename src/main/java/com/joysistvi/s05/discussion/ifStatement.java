package com.joysistvi.s05.discussion;

import org.w3c.dom.ls.LSInput;

import java.util.Scanner;

public class ifStatement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter grade: " );

        int grade = scanner.nextInt();

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid Grade");
            return;
        }

        String remark;

        if (grade >= 90 && grade <= 100){
            remark = "A";
        } else if (grade >= 80) {
            remark = "B";
        } else if (grade >= 75){
            remark = "C";
        } else {
            remark = "F";
        }

        System.out.println("Remark: " + remark);



    }
}
/*
        int num = 50, num2 = 88;
        int x = 0;
        if(num > num2){
            x = num;
        } else {
            x = num2;
        }

        System.out.println(x);
    }
}
        int x = -100;
        String result = "";
        if (x < 0) {
            result = "Negative";
        } else {
            result = "Positive";
        }

        System.out.println(result + " Number");
    }
}

 */