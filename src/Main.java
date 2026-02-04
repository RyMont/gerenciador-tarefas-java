
import javax.swing.JOptionPane;

class Main{
    public static void main(String[] args){
        GerenciadorTarefas gerenciador =  new GerenciadorTarefas();
        int opc;
        
        do{
            opc = Integer.parseInt(JOptionPane.showInputDialog(
            """
               Menu Tarefas

                1 - Adicionar Tarefa
                2 - Remover Tarefa
                3 - Listar Tarefas
                4 - Buscar Tarefa
                5 - Listar Pendentes
                6 - Listar Concluídas
                7 - Concluir Tarefa
                8 - Reabrir Tarefa
                
                9 - Sair
                
            """));

            switch (opc) {
                case 1: gerenciador.adicionarTarefa();
                    break;
            
                case 2: gerenciador.removerTarefa();
                    break;
            
                case 3: gerenciador.listarTarefas();
                    break;

                case 4: gerenciador.buscarTarefa();
                    break;
            
                case 5:gerenciador.listarPendentes();
                    break;

                case 6:gerenciador.listarConcluidas();
                    break;

                case 7:gerenciador.concluirTarefa();
                    break;

                case 8:gerenciador.reabrirTarefa();
                    break;

                case 9: JOptionPane.showMessageDialog(null, "Encerrando o programa...");
                    break;

                default:JOptionPane.showMessageDialog(null, "Opção Inválida, digite novamente.");;
                    break;
            }
        } while (opc != 9);
    }
}