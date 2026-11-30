package modelo;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table (name = "personajes")
@Data

@NoArgsConstructor
public class Personaje {
    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "status")
    private String status;
    @Column(name = "species")
    private String species;
    @Column(name = "type")
    private String type;
    @Column(name = "gender")
    private String gender;

    @OneToOne(mappedBy = "personaje", cascade = CascadeType.ALL, orphanRemoval = true)
    private Origin origin;

    @OneToOne(mappedBy = "personaje", cascade =  CascadeType.ALL, orphanRemoval = true)
    private Location location;

    @Override
    public String toString() {
        return "Personaje{" +
                "gender='" + gender + '\'' +
                ", type='" + type + '\'' +
                ", species='" + species + '\'' +
                ", status='" + status + '\'' +
                ", name='" + name + '\'' +
                ", id=" + id +
                '}';
    }


}