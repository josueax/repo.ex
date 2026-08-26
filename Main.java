import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      char registrar = 0;
      int quantidade_vendas = 0;
      float media = 0;
      float maior_venda = 0;
      float menor_venda = 0;
      float valor = 0;
      float valor_total = 0;

          System.out.println("Fechamento de caixa :");
      do {
        System.out.println("Deseja registrar uma venda 's/n' ");
        registrar = sc.next().charAt(0);

      if(registrar == 'S' || registrar == 's' ){

        System.out.println("Qual o valor da venda ? :");
        valor = sc.nextFloat();
   
         valor_total += valor;
         quantidade_vendas++;

   
      if(quantidade_vendas == 1){
        maior_venda = valor;
        menor_venda = valor;

      }else{
        if(valor > maior_venda){
        maior_venda = valor;
     }

      if(valor < menor_venda){
          menor_venda = valor;
        
         }
        }
       }

    }while (registrar == 'S' || registrar == 's');

    if(quantidade_vendas > 0){
       media = valor_total / quantidade_vendas;

      System.out.println("_______________ FECHAMENTO DE CAIXA _______________");
      System.out.println("quantidade_vendas " + quantidade_vendas);
      System.out.println("valor total " + valor_total);
      System.out.println("media " + media);
      System.out.println("Maior venda " + maior_venda);
      System.out.println("Menor vendar " + menor_venda);
    }else{
      System.out.println("Nenhuma compra foi registrada");
    }
     
     sc.close();

    }
    }