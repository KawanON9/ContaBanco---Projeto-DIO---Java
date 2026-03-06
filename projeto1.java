import java.util.Scanner;


class ContaTerminal{
    
    public static void main(String[] args) {
        System.out.println("-------------------------------");
        System.out.println("Bem-vindo a sua conta do Banco!");
        System.out.println("-------------------------------");

         Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nPor favor, digite o número da Agência: ");
        String agencia = scanner.nextLine();
        
        System.out.print("Usuário: ");
        int numero = scanner.nextInt();
        
        //Limpar Buffer da memória (ENTER)
        scanner.nextLine();
       
        System.out.print("Nome completo: ");
        String nome = scanner.nextLine();
        
        System.out.print("Saldo: R$");
        Float saldo = scanner.nextFloat();
        
        System.out.println("\nOlá " + nome + ",  obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo de R$" + saldo + " já está disponível para saque");
        
        scanner.close();
        
        /*
        * Em caso de usar concat
        *
         System.out.println("\nOlá ".concat(nome)
        .concat(", obrigado por criar uma conta em nosso banco, sua agência é ")
        .concat(agencia)
        .concat(", conta ")
        .concat(String.valueOf(numero)) // Conversão necessária
        .concat(" e seu saldo de R$")
        .concat(String.valueOf(saldo)) // Conversão necessária
        .concat(" já está disponível para saque"));
        */
        
        
    }
}
