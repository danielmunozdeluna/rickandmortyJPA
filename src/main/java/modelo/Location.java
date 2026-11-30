package modelo;

import jakarta.persistence.*;
import lombok.Data;



@Entity
@Table (name = "location")
@Data

public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "url")
    private String url;

    @OneToOne
    @JoinColumn(name = "personaje_id")
    private Personaje personaje;


    @Override
    public String toString() {
        return "Location{" +
                "url='" + url + '\'' +
                ", name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}
