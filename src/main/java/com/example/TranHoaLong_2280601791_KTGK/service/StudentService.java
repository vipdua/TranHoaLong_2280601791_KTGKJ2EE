package com.example.TranHoaLong_2280601791_KTGK.service;

import com.example.TranHoaLong_2280601791_KTGK.model.Student;
import com.example.TranHoaLong_2280601791_KTGK.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.TranHoaLong_2280601791_KTGK.model.Role;
import com.example.TranHoaLong_2280601791_KTGK.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentService implements UserDetailsService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Student registerStudent(Student student) {

        student.setPassword(passwordEncoder.encode(student.getPassword()));

        Role role = roleRepository.findByName("ROLE_STUDENT");

        if (role == null) {
            throw new RuntimeException("ROLE_STUDENT not found in database");
        }

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        student.setRoles(roles);

        return studentRepository.save(student);
    }

    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(int studentId) {
        studentRepository.deleteById(studentId);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Could not find user with username: " + username));

        Set<SimpleGrantedAuthority> authorities = student.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toSet());

        return new User(
                student.getUsername(),
                student.getPassword(),
                authorities);
    }
}