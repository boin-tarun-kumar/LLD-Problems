package parkinglot.strategy.fee;

public interface FeeStrategy {
    double calculateFee(ParkingTicket parkingTicket);
}
