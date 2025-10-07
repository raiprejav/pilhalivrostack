import java.util.EmptyStackException;
import java.util.Scanner;
import java.util.Stack;

public class MenuConsole {

/* Implemente em Java uma pilha de títulos de livros usando exclusivamente a classe java.util.Stack, com capacidade máxima de 10 itens.

Requisitos Mínimos (obrigatórios):

Armazenar apenas o título do livro (String digitada pelo usuário).
Tratar Stack Underflow e Stack Overflow, exibindo também mensagem apropriada.
Fornecer menu no console com as ações:

       1. Colocar livro
    *  2. Retirar livro
    *  3. Ver título do livro do topo da fila
    *  4. Quantidade de livros que estão empilhados
    *  5. Mostrar todos os títulos de livros que estão empilhados */

    //Atributos
    Scanner scanner = new Scanner(System.in);
    Stack<String> pilhaLivros = new Stack<String>();

    public Scanner getScanner() {
        return scanner;
    }

    public void menuPrincipal(){
        int opcao;
        System.out.print("1. Colocar livro\n2. Retirar livro\n3. Ver título do livro do topo da fila\n" +
                "4. Quantidade de livros que estão empilhados\n5. Mostrar todos os títulos de livros que estão" +
                " empilhados\n\nEscolha uma opção: ");
        do{
            opcao = scanner.nextInt();
            if(opcao<1 || opcao>5){
                System.out.print("Opção inválida! Escolha uma opção entre 1 e 5: ");
            }
        }while(opcao<1 || opcao >5);

        scanner.nextLine();             //Limpa o buffer

        switch(opcao){
            case 1:
                colocarLivro();
                break;
            case 2:
                retirarLivro();
                break;
            case 3:
                livroDoTopo();
                break;
            case 4:
                qtdLivrosEmpilhados();
                break;
            case 5:
                mostrarLivrosEmpilhados();
                break;
        }
    }

    public void colocarLivro() throws StackOverflowError{
        if(pilhaLivros.size() > pilhaLivros.capacity()){
            throw new StackOverflowError("A pilha de livros está cheia!");
        }else{
            System.out.print("Informe o nome do livro: ");
            String livro = scanner.nextLine();
            pilhaLivros.push(livro);
            System.out.println("\nO livro " + livro + " foi adicionado à pilha de livros!\n");
            menuPrincipal();
        }
    }

    public void mostrarLivrosEmpilhados(){
        if(!pilhaLivros.isEmpty()){
            System.out.println("\nLivros empilhados:\n");
            for(int i=pilhaLivros.size()-1; i>=0; i--){
                System.out.println(pilhaLivros.elementAt(i));
            }
            System.out.println("\n");
        }else{
            System.out.println("\nA pilha está vazia!\n");
        }
    menuPrincipal();
    }

    public void retirarLivro() {
        try{
            String livro = pilhaLivros.pop();
            System.out.println("\nO livro " + livro + " foi retirado da pilha de livros!\n");
            menuPrincipal();
        } catch (EmptyStackException e) {
            System.err.println("A pilha está vazia! Impossível retirar livros!");
        }
    }

    public void livroDoTopo(){
        if(!pilhaLivros.empty()){
            String livro = pilhaLivros.peek();
            System.out.println("\n" + livro + " está no topo da pilha!\n");
        }else{
            System.out.println("\nA pilha está vazia!\n");
        }
        menuPrincipal();
    }

    public void qtdLivrosEmpilhados(){
        int qtd = pilhaLivros.size();
        System.out.println("\nQuantidade de livros empilhados: " + qtd + "\n");
        menuPrincipal();
    }
}
