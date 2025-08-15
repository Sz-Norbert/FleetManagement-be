package org.example.carsmanagament.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class VehicleUserId implements Serializable {
    private static final long serialVersionUID = -3375993592286421787L;
    @NotNull
    @Column(name = "vehicle_id", nullable = false)
    private UUID vehicleId;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        VehicleUserId entity = (VehicleUserId) o;
        return Objects.equals(this.vehicleId, entity.vehicleId) &&
                Objects.equals(this.userId, entity.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleId, userId);
    }

}