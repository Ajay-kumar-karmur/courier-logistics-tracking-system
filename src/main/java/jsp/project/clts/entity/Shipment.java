package jsp.project.clts.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String trackingNumber;

    private String source;

    private String destination;

    private Double weight;

    private Double shippingCost;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;

    private LocalDate shipmentDate;

    private LocalDate deliveryDate;

    
    
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    
    
    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    
    
    @ManyToOne
    @JoinColumn(name = "delivery_agent_id")
    private DeliveryAgent deliveryAgent;

    
    
    @OneToOne(mappedBy = "shipment", cascade = CascadeType.ALL)
    private Payment payment;

    
    
    @OneToOne(mappedBy = "shipment", cascade = CascadeType.ALL)
    private PackageDetails packageDetails;

    
    
    @OneToMany(mappedBy = "shipment", cascade = CascadeType.ALL)
    private List<TrackingHistory> trackingHistories;

}