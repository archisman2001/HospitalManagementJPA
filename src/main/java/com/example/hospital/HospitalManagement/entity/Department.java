package com.example.hospital.HospitalManagement.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

import javax.print.Doc;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @OneToOne
    private Doctor headDoctor;

    @ToString.Exclude
    @ManyToMany(fetch = FetchType.LAZY)
//    @JoinTable(
//            name = "My_Doc_dpt",
//            joinColumns = @JoinColumn(name="dpt_id"),
//            inverseJoinColumns = @JoinColumn(name="doc_id")
//    )
    private Set<Doctor> doctors=new HashSet<>();
}
