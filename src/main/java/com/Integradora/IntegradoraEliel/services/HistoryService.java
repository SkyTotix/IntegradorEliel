package com.Integradora.IntegradoraEliel.services;


import com.Integradora.IntegradoraEliel.models.HistoryAction;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.util.ArrayStack;

@Service
public class HistoryService {
    private ArrayStack<HistoryAction> historyStack = new ArrayStack<>();



    //Voy agregar una accion al historial
    public void addAction(HistoryAction action){
        historyStack.push(action);

    }

    //Aqui voy a obtener la ultima accion pero sin sacarla de la pila
    public HistoryAction peekLast(){
        return historyStack.peek();
    }
    //Aqui esta lo bueno saco la ultima accion de la pila para deshacerla
    public HistoryAction undo(){
        return historyStack.pop();
    }


}
