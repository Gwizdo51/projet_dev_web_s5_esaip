package fr.gwizdo.springBootDemo.demo.service;

import fr.gwizdo.springBootDemo.demo.dto.request.UserRegisterRequestDto;
import fr.gwizdo.springBootDemo.demo.dto.request.UserSignInRequestDto;
import fr.gwizdo.springBootDemo.demo.model.User;
import fr.gwizdo.springBootDemo.demo.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

//    public List<User> getAllUsers() {
//        return this.userRepository.findAll();
//    }

    public List<User> searchUsersByName(String nameContains) {
        if (nameContains.isEmpty()) {
            return this.userRepository.findAll();
        }
        else {
            return this.userRepository.findByNameContainingIgnoreCase(nameContains);
        }
    }

//    public List<User> getAllUsersOrderedByNumberOfRecipes() {
//        return this.userRepository.
//    }

    public Optional<User> getUserById(Long id) {
        return this.userRepository.findUserById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return this.userRepository.findByEmail(email);
    }

    public void register(UserRegisterRequestDto userRegisterRequestDto) {
        User newUser = new User();
        newUser.setName(userRegisterRequestDto.name());
        newUser.setEmail(userRegisterRequestDto.email());
        newUser.setPassword(this.passwordEncoder.encode(userRegisterRequestDto.password()));
        this.userRepository.save(newUser);
    }

    public String signIn(UserSignInRequestDto userSignInRequestDto) {
        this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                userSignInRequestDto.email(),
                userSignInRequestDto.password()
        ));
//        User authenticatedUser = this.userRepository.findByEmail(userSignInRequestDto.email()).orElseThrow();
        return this.jwtService.generateToken(userSignInRequestDto.email());
    }

    public User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }
}
