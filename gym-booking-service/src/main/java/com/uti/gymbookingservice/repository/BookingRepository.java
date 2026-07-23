package com.uti.gymbookingservice.repository;

import com.uti.gymbookingservice.model.ClassBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<ClassBooking, Long> {

    //Obtiene las reservas realizadas por un socio.
    List<ClassBooking> findByMemberUsername(String memberUsername);

    //Obtiene las reservas pertenecientes a un entrenador
    List<ClassBooking> findByTrainerUsername(String trainerUsername);

}
