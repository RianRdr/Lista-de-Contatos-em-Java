import javax.swing.JOptionPane;
import java.util.ArrayList;


public class ctts {
    ArrayList<String> contatos = new ArrayList<>();

public void adicionarContatos(){ //função para adicionar os contatos
    String nome = JOptionPane.showInputDialog(null, "Digite o nome do contato que deseja adicionar: ");

    String num = JOptionPane.showInputDialog(null, "Digite o número do contato que deseja adicionar: ");

    if(num.length() > 11){ //11 pois é o total de números de um contato
        JOptionPane.showMessageDialog(null, "Número inválido!");
        return;
    }
    contatos.add(nome + " : " + num); //tornando em uma única string
    JOptionPane.showMessageDialog(null, "Contato adicionado!");
}

public void listarContatos(){
    if(contatos.isEmpty()){
        JOptionPane.showMessageDialog(null, "Nenhum contato na lista!");
        return;
    }
    String lista = "=====Contatos====\n";
    for(int i = 0; i < contatos.size(); i++){
        lista += i + 1 + " - " + contatos.get(i) + "\n";
    }
    JOptionPane.showMessageDialog(null, lista);
}

public void removerContato(){
    if(contatos.isEmpty()){
        JOptionPane.showMessageDialog(null, "Nenhum contato cadastrado!");
        return;
    }
    String lista = "=====Contatos====\n";
    for(int i = 0; i < contatos.size(); i++){
        lista += i + 1 + " - " + contatos.get(i) + "\n";
    }
    String opcaoString = JOptionPane.showInputDialog(null, lista + "\nDigite a opção do contato que deseja remover: ");

    int opcao = Integer.parseInt(opcaoString);

    if(opcao < 1 || opcao > contatos.size()){
        JOptionPane.showMessageDialog(null, "Opção inválida!");
        return;
    }
    contatos.remove(opcao - 1);
    JOptionPane.showMessageDialog(null, "Contato removido!");
    return;
}

public void atualizarContato(){
    if(contatos.isEmpty()){
        JOptionPane.showMessageDialog(null, "Nenhum contato na lista!");
        return;
    }
String lista = "=====Contatos====\n";
    for(int i = 0; i < contatos.size(); i++){
        lista += i + 1 + " - " + contatos.get(i) + "\n";
    }
    String opcaoString = JOptionPane.showInputDialog(null, lista + "\nDigite a opção do contato que deseja alterar: ");

    int opcao = Integer.parseInt(opcaoString);

    if(opcao < 1 || opcao > contatos.size()){
        JOptionPane.showMessageDialog(null, "Opção inválida!");
        return;
    }
    String nome = JOptionPane.showInputDialog(null, "Digite o nome do novo contato:");
    String num = JOptionPane.showInputDialog(null, "Digite o número do novo contato:");

    contatos.set(opcao - 1, nome + " : " + num);
    JOptionPane.showMessageDialog(null, "Contato atualizado!");
    return;
} 

public void buscarContato(){
    if(contatos.isEmpty()){
        JOptionPane.showMessageDialog(null, "Nenhum contato na lista!");
        return;
    }

    String busca = JOptionPane.showInputDialog(null, "Digite o nome do contato que deseja buscar: ");

    String resultado = "=====Resultado da Busca=====\n";
    boolean encontrado = false;

    for(String contato : contatos){
        if(contato.contains(busca)){
            resultado += contato + "\n";
            encontrado = true;
        }
    }
    if(encontrado == true){
    JOptionPane.showMessageDialog(null, resultado);
    }
    else{
        JOptionPane.showMessageDialog(null, "Nenhum contato encontrado!");
    }
}

public void limparContatos(){
    contatos.clear();
    JOptionPane.showMessageDialog(null, "Todos os contatos foram removidos!");
}

    public static void main(String[] args) throws Exception {
    ctts ctts = new ctts();
        int opcao = 0;

       do{
         String opcaoString = JOptionPane.showInputDialog(null, "Escolha uma opção:\n" +
        "1- Cadastrar Contato" +
        "\n2- Listar Contatos" +
        "\n3- Remover Apenas 1 Contato" +
        "\n4- Atualizar Contato" +
        "\n5- Buscar Contato" +
        "\n6- Remover Todos os Contatos" +
        "\n0 - Sair");

        opcao = Integer.parseInt(opcaoString);
        if(opcao != 0){
            switch(opcao){
                case 1:
                ctts.adicionarContatos();
                break;

                case 2:
                ctts.listarContatos();
                break;
                
                case 3:
                ctts.removerContato();
                break;

                case 4:
                ctts.atualizarContato();
                break;
                
                case 5: 
                ctts.buscarContato();
                break;

                case 6:
                ctts.limparContatos();
                break;

                default: 
                JOptionPane.showMessageDialog(null, "Opção Ínvalida!");
            }
        }

    } while(opcao != 0);
    }
}
