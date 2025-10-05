package com.example.springsecurity.Service;


import com.example.springsecurity.Dtos.DtosUser;
import com.example.springsecurity.Entity.Roles;
import com.example.springsecurity.Entity.User;
import com.example.springsecurity.Repository.RolesRepositorys;
import com.example.springsecurity.Repository.UserRepositoy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
public class ServiceUser {
    @Autowired
    private RolesRepositorys rolesRepositorys;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private UserRepositoy userRepositoy;
    public void salveUser(DtosUser userDto) {
       var userEntity =new  User();

        if(userDto.name()!=null){
            userEntity.setUsername(userDto.name());
        }
        else{
            throw new ResponseStatusException(HttpStatusCode.valueOf(400));
        }
        if(userDto.password()!=null){
            userEntity.setPassword(bCryptPasswordEncoder.encode(userDto.password()));
        }else{
            throw new ResponseStatusException(HttpStatusCode.valueOf(400));
        }

        var roleuser = rolesRepositorys.findByName(Roles.Values.BASIC.name())
                .orElseGet(()->{
            Roles role = new Roles();
            role.setName(Roles.Values.BASIC.name()); // "Basic"
            return rolesRepositorys.save(role);
        });
        userEntity.setRoles(Set.of(roleuser));
        userRepositoy.save(userEntity);





    }

    public List<User> listgetAll() {
        return userRepositoy.findAll();
    }
}
