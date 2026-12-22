package erp.mediator.p2;

/**
 * 出库中介者
 */
public interface ShipmentMediator {
    /** TODO: 协调出库 */
    ShipmentResult ship(ShipmentOrder order);
}
