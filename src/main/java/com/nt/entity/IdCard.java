package com.nt.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "IDCARD_OTOM_BD")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "no"
)
public class IdCard {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "IDCARD_NO")
    private Integer no;

    @Column(length = 20, name = "IDCARD_STATUS")
    @NonNull
    private String status;

    @OneToOne(mappedBy = "card", cascade = CascadeType.ALL)
    private Student student;

}
