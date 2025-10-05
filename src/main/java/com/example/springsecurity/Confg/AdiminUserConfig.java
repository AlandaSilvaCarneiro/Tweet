package com.example.springsecurity.Confg;


import com.example.springsecurity.Entity.Roles;
import com.example.springsecurity.Entity.User;
import com.example.springsecurity.Repository.RolesRepositorys;
import com.example.springsecurity.Repository.UserRepositoy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Configuration
public class AdiminUserConfig implements CommandLineRunner {
    @Autowired
    private UserRepositoy userRepositoy;

    @Autowired
    private RolesRepositorys rolesRepositorys;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private static final Logger logger = LoggerFactory.getLogger(AdiminUserConfig.class);


    @Override
    @Transactional
    public void run(String... args) throws Exception {

            adminBancoCriação();
            basicCriação();

    }

    public void adminBancoCriação(){
        var roleAdmin = rolesRepositorys.findByName(Roles.Values.ADMIN.name())
                .orElseGet(() -> {
                    Roles role = new Roles();
                    role.setName(Roles.Values.ADMIN.name()); // "ADMIN"
                    return rolesRepositorys.save(role);
                });;

        var useAdmin = userRepositoy.findByUsername("admin");
        useAdmin.ifPresentOrElse(
                user -> {
                    System.out.println("admin ja existe");
                },
                () -> {
                    var user = new User();
                    user.setUsername("admin");
                    user.setPassword(passwordEncoder.encode("123"));
                    user.setRoles(Set.of(roleAdmin));
                    userRepositoy.save(user);

                }


        );
    }

    public void basicCriação(){
        var roleBasic = rolesRepositorys.findByName(Roles.Values.BASIC.name())
                .orElseGet(() -> {
                    Roles role = new Roles();
                    role.setName(Roles.Values.BASIC.name()); // "Basic"
                    return rolesRepositorys.save(role);
                });

        var userBasic = userRepositoy.findByUsername("basic");
        userBasic.ifPresentOrElse(
                user -> {
                    System.out.println("user basic ja existe");
                },
                () -> {
                    var user = new User();
                    user.setUsername("basic");
                    user.setPassword(passwordEncoder.encode("321"));
                    user.setRoles(Set.of(roleBasic));
                    userRepositoy.save(user);

                }


        );
    }
}
