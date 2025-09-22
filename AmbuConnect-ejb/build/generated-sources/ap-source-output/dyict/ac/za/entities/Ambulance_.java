package dyict.ac.za.entities;

import dyict.ac.za.entities.Driver;
import dyict.ac.za.entities.Paramedic;
import dyict.ac.za.entities.Patient;
import java.time.LocalDateTime;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2025-09-22T15:53:30")
@StaticMetamodel(Ambulance.class)
public class Ambulance_ { 

    public static volatile SingularAttribute<Ambulance, Double> currentLat;
    public static volatile SingularAttribute<Ambulance, LocalDateTime> request_time;
    public static volatile SingularAttribute<Ambulance, Driver> driver;
    public static volatile SingularAttribute<Ambulance, Patient> patient;
    public static volatile SingularAttribute<Ambulance, Paramedic> paramedic;
    public static volatile SingularAttribute<Ambulance, String> vehicleNumber;
    public static volatile SingularAttribute<Ambulance, Double> currentLng;
    public static volatile SingularAttribute<Ambulance, Integer> request_id;
    public static volatile SingularAttribute<Ambulance, String> status;

}