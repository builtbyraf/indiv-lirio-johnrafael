package com.joysistvi.s05.discussion;

public class ifStatement {

    public static void main(String[] args) {

        int grade = 101;
        String remark = "";

        if (grade >= 90 && grade <= 100){
            remark = "A";
        } else if (grade >= 80) {
            remark = "B";
        } else if (grade >= 75){
            remark = "C";
        } else if (grade <= 74 ) {
            remark = "F";
        } else {
            remark = "Invalid Input";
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