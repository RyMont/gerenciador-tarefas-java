class Tarefa{
    private int idTarefa;
    private String descricaoTarefa;
    private boolean statusTarefa;

    Tarefa(){
        this(0 ,"", false);
    }

    Tarefa(int id, String descricao, boolean  status){
        idTarefa = id;
        descricaoTarefa = descricao;
        statusTarefa = status;
    }

    public void concluirTarefa(){
        statusTarefa = true;
    }

    public void reabrirTarefa(){
        statusTarefa = false;
    }

    public int getIdTarefa(){
        return idTarefa;
    }

    public String getDescricaoTarefa(){
        return descricaoTarefa;
    }

    public boolean getStatusTarefa(){
        return statusTarefa;
    }

    public void setIdTarefa(int id){
        idTarefa = id;
    }

    public void setDescricaoTarefa(String status){
        descricaoTarefa = status;
    }
}