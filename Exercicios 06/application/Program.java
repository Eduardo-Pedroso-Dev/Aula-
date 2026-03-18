package application;

import java.util.Locale;
import java.util.Scanner;
import entities.util;

    public class Program {

        /**
         * @param args
         */
        public static void main(String[] args) {    // main start
            
            Locale.setDefault(Locale.US);
            Scanner sc = new Scanner(System.in);
            util util;

            System.out.print("Enter account number: ");  // clinte entra com a conta e nome da conta
            int number = sc.nextInt();
            System.out.print("Enter account holder: ");
            sc.nextLine();  // consumir a quebra de linha pendente
            String holder = sc.nextLine();
            System.out.print("Is there an initial deposit (y/n)? "); 
            char response = sc.next().charAt(0);

            if (response == 'y') {                                        //  se feito deposito inicia, printat o valor depositado
                System.out.print("Enter initial deposit value: ");
                double initialDeposit = sc.nextDouble();
                util = new util(number, holder, initialDeposit);
            }
                else {
                util = new util(number, holder);
                }
            System.out.println();
            System.out.println("Account data: ");
            System.out.println(util);

            System.out.println();
            System.out.print("Enter a deposit value: ");
            double depositValue = sc.nextDouble();
            util.deposit(depositValue);
            System.out.println("Updated account data: ");
            System.out.println(util); // printa os dados atualizados da conta
           
            System.out.println();
            System.out.print("Enter a withdraw value: ");
            double withdrawValue = sc.nextDouble();
            util.withdraw(withdrawValue);
            System.out.println("Updated account data: ");
            System.out.println(util);
            


            sc.close();
        }
    }


