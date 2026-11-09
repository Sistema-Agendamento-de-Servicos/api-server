package ruandev.com.systemspringboot.domain;

import jakarta.validation.constraints.NotNull;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ruandev.com.systemspringboot.util.StatusType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "tb_shedulling")
public class Scheduling {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "date is empty")
    private LocalDate data;
    @NotNull(message = "time is empty")
    private LocalTime time;
    @NotEmpty(message = "services is empty")
    @ManyToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JoinTable(
            name = "service_scheduling",
            joinColumns = @JoinColumn(name = "id_scheduling"),
            inverseJoinColumns = @JoinColumn(name = "id_service")

    )
    private Set<Servico> services = new HashSet<>();
    @Enumerated(EnumType.STRING)
    private StatusType status = StatusType.PENDENTE;
    @ManyToOne()
    @JoinColumn(name = "id_vehicle")
    private Vehicle vehicle;
    @NotNull(message = "client is empty")
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_user")
    private User user;

    @PrePersist
    private void prePersist() {
        if(status == null){
            status = StatusType.PENDENTE;
        }
    }
}
