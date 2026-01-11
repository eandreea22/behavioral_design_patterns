
package chain;

public final class PayloadValidationHandler extends Handler {
    @Override public void handle(Request r) {
        if (r.payload == null || r.payload.isBlank()) throw new RuntimeException("Invalid payload");
        System.out.println("Payload OK");
        super.handle(r);
    }
}
