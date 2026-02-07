import java.util.Calendar;

public class Principal {
       //Atributos
       private static Aluno aluno;
       private static Endereco endereco;
       //Método main
       public static void main (String args[]) {
           int idade;
           Calendar data = Calendar.getInstance();
           data.set(1980, 10, 23);
           endereco = new Endereco ();
        //    endereco.definirPais("Brasil");
           endereco.setEstado("RJ");
           endereco.setCidade("Rio de Janeiro");
           endereco.setBairro("Avenida Rio Branco");
           endereco.setNumero("156A");
           endereco.setCep("20040901");
           endereco.setComplemento("Bloco 03 - Ap 20.005");
           aluno = new Aluno ("Marco Antônio", data ,901564098 , endereco);
           aluno.atualizarIdade();
           idade = aluno.recuperarIdade();

             System.out.println("\n===== ENDEREÇO =====");
        System.out.println("Estado: " + endereco.getEstado());
          System.out.println("Cidade: " + endereco.getCidade());
        System.out.println("Bairro: " + endereco.getBairro());
        System.out.println("Número: " + endereco.getNumero());
        System.out.println("CEP: " + endereco.getCep());
        System.out.println("Complemento: " + endereco.getComplemento());
       }
}