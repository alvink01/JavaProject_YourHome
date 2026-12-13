package yourhome;

public class Offer {
    private static int nextId = 1;

    private final int id;
    private final Provider provider;
    private final String requestDescription;
    private double price;
    private OfferStatus status;
    private RequestStatus requestStatus;

    public Offer(Provider provider, String requestDescription, double price) {
        this.id = nextId++;
        this.provider = provider;
        this.requestDescription = requestDescription;
        this.price = price;
        this.status = OfferStatus.PENDING;
        this.requestStatus = RequestStatus.OPEN;
    }

    public void accept() {
        status = OfferStatus.ACCEPTED;
        requestStatus = RequestStatus.ASSIGNED;
    }

    public void reject() {
        status = OfferStatus.REJECTED;
        requestStatus = RequestStatus.OPEN;
    }

    public int getId() { return id; }
    public Provider getProvider() { return provider; }
    public String getRequestDescription() { return requestDescription; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public OfferStatus getStatus() { return status; }
    public RequestStatus getRequestStatus() { return requestStatus; }

    @Override
    public String toString() {
        return "Offer #" + id + " | " + provider.getName() + " | Request: " + requestDescription
                + " | Price: " + String.format("%.2f", price)
                + " | " + status + " | Request is " + requestStatus;
    }
}