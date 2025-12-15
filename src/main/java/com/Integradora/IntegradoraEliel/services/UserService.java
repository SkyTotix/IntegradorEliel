package com.Integradora.IntegradoraEliel.services;

import com.Integradora.IntegradoraEliel.datastructures.Node;
import com.Integradora.IntegradoraEliel.datastructures.SinglyLinkedList;
import com.Integradora.IntegradoraEliel.models.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private SinglyLinkedList<User> users = new SinglyLinkedList<>();
    private Long nextId = 1L;

    //Siguiendo la misma logica que en el otro servicio como en el de los libros
    //vamos a crear un nuevo usuario
    public User addUser(User user){
        user.setId(nextId);
        nextId++;
        users.add(user);
        return user;
    }
    //Ahora voy a obtener a todos los usuarios
    public Object[] getAllUsers(){
        return users.toArray();//Retorno directamente el arreglo
    }

    //Aqui los obtengo por ID
    public User getUserById(Long id){
        Node<User> current = users.getHead(); //Empiezo desde la cabeza
        //Recorro la lista enlazada
        while (current != null){
            if (current.data.getId().equals(id)){
                return current.data;//Si encuentro el usuario con el ID igual al que me pasaron lo retorno
            }
            current = current.next; //Sigo al siguiente nodo
        }
        return null;//Si no lo encuentro retorno null
    }

}
