package com.galandnoah.prestavice.artisan.service;

import com.galandnoah.prestavice.artisan.dto.RegisterArtisanRequest;
import com.galandnoah.prestavice.artisan.dto.RegisterArtisanResponse;
import com.galandnoah.prestavice.artisan.entity.Artisan;
import com.galandnoah.prestavice.artisan.repository.ArtisanRepository;
import com.galandnoah.prestavice.auth.dto.RegisterRequest;
import com.galandnoah.prestavice.auth.dto.RegisterUserResponse;
import com.galandnoah.prestavice.auth.entity.Role;
import com.galandnoah.prestavice.auth.entity.User;
import com.galandnoah.prestavice.auth.entity.UserRole;
import com.galandnoah.prestavice.auth.repository.RoleRepository;
import com.galandnoah.prestavice.auth.repository.UserRepository;
import com.galandnoah.prestavice.auth.service.AuthService;
import com.galandnoah.prestavice.common.Response;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class ArtisanService {
    private final ArtisanRepository artisanRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final RoleRepository roleRepository;

    //REGISTER
    @Transactional
    public Response<Object> register (RegisterArtisanRequest request)
    {
        log.info("Enregistrement d'un nouvel artisan");
        //We create user account
        RegisterRequest userRequest = request.getUser();


        if (userRepository.existsByEmail(userRequest.getEmail()))
        {
            log.warn("User with email already exist");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cette email est deja prise");
        }

        //Generate bcrypt password
        String hashedPassword = encoder.encode(userRequest.getPassword());

        //Define User instance, then set new value
        User user = User.builder()
                .lastname(userRequest.getLastname())
                .firstname(userRequest.getFirstname())
                .password(hashedPassword)
                .email(userRequest.getEmail())
                .isActive(true)
                .build();

        //Set default role to ROLE_USER
        Role userRole = roleRepository.findByName(UserRole.ROLE_USER)
                .orElseThrow(()-> new RuntimeException("Error: Role is not found"));

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);

        if (userRequest.getRole() != null && userRequest.getRole() != UserRole.ROLE_USER)
        {
            Role role = roleRepository.findByName(userRequest.getRole())
                    .orElseThrow(()-> new RuntimeException("Error: Role is not found"));
            roles.add(role);
        }

        // save user
        User saved =    userRepository.save(user);


        //Now we create artisan account
        Artisan artisan = Artisan.builder()
                .user(user)
                .bio(request.getBio())
                .city(request.getCity())
                .phoneNumber(request.getPhoneNumber())
                .service(request.getService())
                .isCertified(false)
                .build();

        Artisan savedArtisan = artisanRepository.save(artisan);
        log.info("Artisan registered with success");

        User user_artisan = savedArtisan.getUser();

        RegisterArtisanResponse response =  RegisterArtisanResponse.builder()
                .lastname(user_artisan.getLastname())
                .firstname(user_artisan.getFirstname())
                .email(user_artisan.getEmail())
                .phoneNumber(savedArtisan.getPhoneNumber())
                .service(savedArtisan.getService())
                .city(savedArtisan.getCity())
                .bio(savedArtisan.getBio())
                .id(savedArtisan.getId())
                .isCertified(savedArtisan.getIsCertified())
                .build();

        return Response.builder()
                .data(response)
                .responseCode(201)
                .responseMessage("SUCCESS")
                .build();
    }
}
