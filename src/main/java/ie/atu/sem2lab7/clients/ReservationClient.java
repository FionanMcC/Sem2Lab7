package ie.atu.sem2lab7.clients;

import ie.atu.sem2lab7.model.Reservation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="reservation-service", url="http://localhost:8080")
public interface ReservationClient {
    @GetMapping("/reservations/{id}")
    Reservation getReservation(@PathVariable Long id);
}
