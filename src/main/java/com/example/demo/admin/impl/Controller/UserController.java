package com.example.demo.admin.impl.Controller;

import com.example.demo.Entity.User;
import com.example.demo.jwt.JwtUtil;
import com.example.demo.user.repo.UserRepository;
import com.example.demo.xml.XmlService;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserRepository userRepository;

    @Autowired
    XmlService xmlService;

    @Autowired
    JwtUtil jwtUtil;


    @PostMapping("/upload")
    public ResponseEntity<String> uploadXml(@RequestParam("file") MultipartFile file ){

        if (file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Uploaded xml is empty");
        }

        try {
            InputStream inputStream = file.getInputStream();
            List<User> users = xmlService.loadUsersFromXml(inputStream);
            userRepository.saveAll(users);
            return ResponseEntity.ok("Users saved successfully");
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadXml() throws JAXBException, IOException {
        List<User> users = userRepository.findAll();
        xmlService.saveUsersToXml(users);
        File file = new File("users.xml");
        byte[] fileContent = Files.readAllBytes(file.toPath());
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=users.xml").contentType(MediaType.APPLICATION_XML).body(fileContent);
    }
}
