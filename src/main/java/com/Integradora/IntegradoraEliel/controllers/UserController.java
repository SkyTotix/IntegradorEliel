package com.Integradora.IntegradoraEliel.controllers;

import com.Integradora.IntegradoraEliel.models.User;
import com.Integradora.IntegradoraEliel.services.UserService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;
    //Inyecto el servicio de usuarios
    public UserController(UserService userService){
        this.userService =userService;
    }
    //Creo un nuevo usuario
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User created = userService.addUser(user);
        return ResponseEntity.ok(created);

    }
    //Obtengo todos los usuarios
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());//Retorno la lista de usuarios
    }
    //Obtengo un usuario por su ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        User user = userService.getUserById(id);
        if (user != null){
            return ResponseEntity.ok(user);//Si encuentro el usuario lo retorno
        }
        return ResponseEntity.notFound().build();//Si no lo encuentro retorno un 404
    }


}
