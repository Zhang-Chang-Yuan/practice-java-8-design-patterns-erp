package erp.mediator.p2;

/** 出库中介者。 */
public interface ShipmentMediator {
    ShipmentResult ship(ShipmentOrder order);
}
