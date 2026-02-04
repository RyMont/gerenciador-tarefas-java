
import java.util.ArrayList;
import javax.swing.JOptionPane;


class GerenciadorTarefas{
    ArrayList<Tarefa> listaTarefas = new ArrayList<Tarefa>();
    private int proxId = 1;

    public void listarTarefas(){
        for(Tarefa tarefa : listaTarefas){
            JOptionPane.showMessageDialog(null, 
            "Tarefa: " +tarefa.getDescricaoTarefa() + "\n" +
            "ID: " +tarefa.getIdTarefa() + "\n" +
            "Concluida? " +tarefa.getStatusTarefa());
        }
    }

    public void adicionarTarefa(){
        Tarefa novaTarefa = new Tarefa();
        novaTarefa.setIdTarefa(proxId);
        proxId++;
        novaTarefa.setDescricaoTarefa(JOptionPane.showInputDialog("Digite a tarefa: "));
        while (novaTarefa.getDescricaoTarefa().trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "Tarefa não pode ser vazia. Digite novamente");
            novaTarefa.setDescricaoTarefa(JOptionPane.showInputDialog("Digite a tarefa: "));
        } 
        listaTarefas.add(novaTarefa);
    }

    public void removerTarefa(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Digite o Id da tarefa a ser removida: "));
        for (int i = 0; i < listaTarefas.size(); i++) {
            if (listaTarefas.get(i).getIdTarefa() == id) {
                listaTarefas.remove(i);
                JOptionPane.showMessageDialog(null, "Tarefa removida.");
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Tarefa não encontrada.");
    }

    public void buscarTarefa(){
        int idBuscar = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID da tarefa a ser buscado: "));
        for (Tarefa tarefa : listaTarefas){
            if (tarefa.getIdTarefa() == idBuscar){
                JOptionPane.showMessageDialog(null, 
                "Tarefa: " +tarefa.getDescricaoTarefa() + "\n" +
                "Concluida? " +tarefa.getStatusTarefa());
            }
        }
    }

    public void listarConcluidas(){
        for (Tarefa tarefa : listaTarefas){
            if (tarefa.getStatusTarefa() == true){
                JOptionPane.showMessageDialog(null, 
                "Tarefa: " +tarefa.getDescricaoTarefa() + "\n" +
                "ID: " +tarefa.getIdTarefa());
            }
        }
    }

    public void listarPendentes(){
        for (Tarefa tarefa : listaTarefas){
            if (tarefa.getStatusTarefa() == false){
                JOptionPane.showMessageDialog(null, 
                "Tarefa: " +tarefa.getDescricaoTarefa() + "\n" +
                "ID: " +tarefa.getIdTarefa());
            }
        }
    }

    public void concluirTarefa(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID da tarefa a ser concluída: "));
        for (Tarefa tarefa : listaTarefas) {
            if (tarefa.getIdTarefa() == id) {
                tarefa.concluirTarefa();
                JOptionPane.showMessageDialog(null, "Tarefa concluída.");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Tarefa não encontrada.");
    }

    public void reabrirTarefa(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID da tarefa a ser reaberta: "));
        for (Tarefa tarefa : listaTarefas) {
            if (tarefa.getIdTarefa() == id) {
                tarefa.reabrirTarefa();
                JOptionPane.showMessageDialog(null, "Tarefa reaberta");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Tarefa não encontrada.");
    }
}