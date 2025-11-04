package org.example.controller;

import org.example.models.UserModel;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // GET: Obtener todos los usuarios
    @GetMapping
    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }

    // GET: Obtener usuario por ID
    @GetMapping("/{id}")
    public Optional<UserModel> getUserById(@PathVariable String id) {
        return userRepository.findById(id);
    }

    // POST: Crear nuevo usuario
    @PostMapping
    public UserModel createUser(@RequestBody UserModel newUser) {
        return userRepository.save(newUser);
    }

    // PUT: Actualizar usuario existente
    @PutMapping("/{id}")
    public UserModel updateUser(@PathVariable String id, @RequestBody UserModel updatedUser) {
        updatedUser.setId(id); // Asegura que se actualice el documento correcto
        return userRepository.save(updatedUser);
    }

    // DELETE: Eliminar usuario por ID
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable String id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "Usuario eliminado";
        } else {
            return "Usuario no encontrado";
        }
    }
}
