package hust.soict.computerscience.lab01;

import javax.swing.JOptionPane;

public class EquationSolver{
    public static void main(String[] args) {
        String strOption = JOptionPane.showInputDialog(null,
        "Choose equation type to solve:\n 1. First-degree equation with one variable.\n 2. System of first-degree equations with two variables.\n 3. Second-degree equation with one variables.\n (Enter 1, 2, 3)",
        "Menu", JOptionPane.QUESTION_MESSAGE);
        int option = Integer.parseInt(strOption);

        switch(option){
            case 1:
                Linear();
                break;
            case 2:
                LinearSystem();
                break;
            case 3:
                Quadratic();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Try again", "ERROR", JOptionPane.INFORMATION_MESSAGE);
        }
        System.exit(0);
    }

    private static void Linear(){
        double a = Double.parseDouble(JOptionPane.showInputDialog("Solving ax+b=0 (a!=0)\nEnter a: "));
        if(a==0){
            JOptionPane.showMessageDialog(null, "Invalid input", "ERROR", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
        double b = Double.parseDouble(JOptionPane.showInputDialog("Solving ax+b=0 (a!=0)\nEnter b: "));
        double x = - b / a;
        JOptionPane.showMessageDialog(null, "x = " + x);
    }

    private static void LinearSystem(){
        double a11 = Double.parseDouble(JOptionPane.showInputDialog("Solving:\n"
        + "\ta11x1 + a12x2 = b1\n"
        + "\ta21x1 + a22x2 = b2\n"
        + "Enter a11: "));
        double a12 = Double.parseDouble(JOptionPane.showInputDialog("Solving:\n"
        + "\ta11x1 + a12x2 = b1\n"
        + "\ta21x1 + a22x2 = b2\n"
        + "Enter a12: "));
        double b1 = Double.parseDouble(JOptionPane.showInputDialog("Solving:\n"
        + "\ta11x1 + a12x2 = b1\n"
        + "\ta21x1 + a22x2 = b2\n"
        + "Enter b1: "));
        double a21 = Double.parseDouble(JOptionPane.showInputDialog("Solving:\n"
        + "\ta11x1 + a12x2 = b1\n"
        + "\ta21x1 + a22x2 = b2\n"
        + "Enter a21: "));
        double a22 = Double.parseDouble(JOptionPane.showInputDialog("Solving:\n"
        + "\ta11x1 + a12x2 = b1\n"
        + "\ta21x1 + a22x2 = b2\n"
        + "Enter a22: "));
        double b2 = Double.parseDouble(JOptionPane.showInputDialog("Solving:\n"
        + "\ta11x1 + a12x2 = b1\n"
        + "\ta21x1 + a22x2 = b2\n"
        + "Enter b2: "));

        double D = a11*a22 - a12*a21;
        double D1 = b1*a22 - a12*b2;
        double D2 = a11*b2 - b1*a21;

        if(D != 0){
            double x1 = D1/D;
            double x2 = D2/D;
            JOptionPane.showMessageDialog(null, "x1 = " + x1 +"\nx2 = " + x2);
        }else if(D1 == 0 && D2 ==0) JOptionPane.showMessageDialog(null, "Infinitely many solutions.");
        else JOptionPane.showMessageDialog(null, "No solution.");
    }

    private static void Quadratic(){
        double a = Double.parseDouble(JOptionPane.showInputDialog("Solving ax²+bx=c=0 (a!=0)\nEnter a: "));
        if(a==0){
            JOptionPane.showMessageDialog(null, "Invalid input", "ERROR", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
        double b = Double.parseDouble(JOptionPane.showInputDialog("Solving ax²+bx=c=0 (a!=0)\nEnter b: "));
        double c = Double.parseDouble(JOptionPane.showInputDialog("Solving ax²+bx=c=0 (a!=0)\nEnter c: "));
        double delta = b*b - 4*a*c;

        if(delta > 0){
            double x1 = (-b + Math.sqrt(delta)) / (2*a);
            double x2 = (-b - Math.sqrt(delta)) / (2*a);
            JOptionPane.showMessageDialog(null, "Two distint real roots:\nx1 = " + x1 + "; x2 = " + x2);
        }else if(delta < 0) JOptionPane.showMessageDialog(null, "No real root.");
        else{
            double x = -b / (2*a);
            JOptionPane.showMessageDialog(null, "Double root:\nx = " + x);
        }
    }
}