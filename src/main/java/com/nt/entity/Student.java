package com.nt.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ListIndexBase;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
@Entity
@Table(name = "STUDENT_OTOM_BD")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "no"
)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "STUDENT_NO")
    private Integer no;

    @Column(length = 20, name = "STUDENT_NAME")
    @NonNull
    private String name;

    @Column(length = 20, name = "STUDENT_BRANCH")
    @NonNull
    private String branch;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "IDCARD_NO", referencedColumnName = "IDCARD_NO")
    @NonNull
    private IdCard card;

}
