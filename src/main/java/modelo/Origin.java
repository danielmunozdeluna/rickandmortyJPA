package modelo;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table (name = "origin")
@Data

public class Origin {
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
        return "Origin{" +
                "url='" + url + '\'' +
                ", name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}