package com.acme;

import com.acme.shared.infrastructure.eventbus.EventBus;
import com.acme.arrival_station_booking.application.ArrivalStationBookingCancelledHandler;
import com.acme.arrival_station_booking.application.ArrivalStationBookingCancellation;
import com.acme.arrival_station_booking.application.StationSlotRelease;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBooking;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingId;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingRepository;
import com.acme.arrival_station_booking.domain.booking.UserId;
import com.acme.arrival_station_booking.domain.station.Station;
import com.acme.arrival_station_booking.domain.station.StationId;
import com.acme.arrival_station_booking.domain.station.StationRepository;
import com.acme.arrival_station_booking.infrastructure.inmemory.FakeArrivalStationBookingRepository;
import com.acme.arrival_station_booking.infrastructure.inmemory.FakeStationRepository;

/**
 * Câblage manuel (ce que ferait Spring/Quarkus/...) et scénario de bout en bout,
 * sur de vrais agrégats persistés dans des repositories in-memory.
 */
public class EventBusExample {

    private static final StationId ARRIVAL_STATION_ID = new StationId("station-lyon-part-dieu");
    private static final ArrivalStationBookingId BOOKING_ID = new ArrivalStationBookingId("resa-1234");
    private static final UserId USER_ID = new UserId("user-42");

    private final ArrivalStationBookingRepository bookingRepository = new FakeArrivalStationBookingRepository();
    private final StationRepository stationRepository = new FakeStationRepository();

    public static void main(String[] args) {
        EventBusExample example = new EventBusExample();
        ArrivalStationBookingCancellation cancellationUseCase = example.wireApplication();

        example.givenAConfirmedBookingWithAnOccupiedSlot();

        example.printState("Avant");
        cancellationUseCase.execute(USER_ID, BOOKING_ID);
        example.printState("Après");
        
        // [Avant] ArrivalStationBooking[id=resa-1234, owner=user-42, arrivalStation=station-lyon-part-dieu, status=CONFIRMED]
        // [Avant] Station[id=station-lyon-part-dieu, availableSlots=9/10]
        // [Après] ArrivalStationBooking[id=resa-1234, owner=user-42, arrivalStation=station-lyon-part-dieu, status=CANCELLED]
        // [Après] Station[id=station-lyon-part-dieu, availableSlots=10/10]
    }

    /** Jeu de données initial :
     *      une réservation qui occupe un créneau de la station d'arrivée. */
    private void givenAConfirmedBookingWithAnOccupiedSlot() {
        bookingRepository.save(new ArrivalStationBooking(BOOKING_ID, USER_ID, ARRIVAL_STATION_ID));

        Station arrivalStation = new Station(ARRIVAL_STATION_ID, 10);
        arrivalStation.bookSlot(BOOKING_ID);
        stationRepository.save(arrivalStation);
    }

    /** Câblage manuel (ce que ferait Spring/Quarkus/...) :
     *      le handler s'abonne au bus, le cas d'usage y publie. */
    private ArrivalStationBookingCancellation wireApplication() {
        EventBus eventBus = new EventBus();
        StationSlotRelease stationSlotRelease = new StationSlotRelease(stationRepository);
        ArrivalStationBookingCancellation bookingCancellation = new ArrivalStationBookingCancellation(bookingRepository, eventBus);

        new ArrivalStationBookingCancelledHandler(eventBus, stationSlotRelease);

        return bookingCancellation;
    }

    private void printState(String label) {
        System.out.println("[" + label + "] " + bookingRepository.get(BOOKING_ID));
        System.out.println("[" + label + "] " + stationRepository.get(ARRIVAL_STATION_ID));
    }
}
