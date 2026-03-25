package todoListApp;
public class Task {
String descricao;
boolean tarefaCompleta;


Task(String descricao){
    this.descricao = descricao;
    this.tarefaCompleta = false;
}


@Override
public String toString(){
    return(tarefaCompleta ? "[Completo]" : "[Incompleto]")+descricao;
}
}
