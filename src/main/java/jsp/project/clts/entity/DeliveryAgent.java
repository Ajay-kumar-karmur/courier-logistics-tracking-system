package jsp.project.clts.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(length = 10, unique = true, nullable = false)
    private String contact;

    @Column(unique = true, nullable = false)
    private String vehicleNumber;

    private Boolean availability;

    private Double rating;

    @OneToMany(
            mappedBy = "deliveryAgent",
            cascade = CascadeType.ALL
    )
    @JsonIgnore
    private List<Shipment> shipments;

}