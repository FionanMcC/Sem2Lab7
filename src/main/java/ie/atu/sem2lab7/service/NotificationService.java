package ie.atu.sem2lab7.service;

import ie.atu.sem2lab7.model.Notification;
import ie.atu.sem2lab7.clients.ReservationClient;
import ie.atu.sem2lab7.model.Reservation;
import org.springframework.stereotype.Service;


import java.time.LocalDate;


@Service
public class NotificationService {
    private final ReservationClient reservationClient;

    public NotificationService(ReservationClient reservationClient) {
        this.reservationClient = reservationClient;
    }

    public Notification createNotification(Long reservationID)
    {
        Reservation reservation = reservationClient.getReservation(reservationID);
        Notification notification = new Notification();
        notification.setReservationId(reservationID);
        notification.setEquipmentTag(reservation.getEquipmentTag());
        notification.setStudentEmail(reservation.getStudentEmail());
        notification.setNotificationDate(LocalDate.now());
        return notification;
    }
}
