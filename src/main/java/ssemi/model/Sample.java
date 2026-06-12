package ssemi.model;

public class Sample {

    private final String sampleId;
    private final String name;
    private final String spec;
    private int stock;

    public Sample(String sampleId, String name, String spec, int stock) {
        this.sampleId = sampleId;
        this.name = name;
        this.spec = spec;
        this.stock = stock;
    }

    public String getSampleId() { return sampleId; }
    public String getName()     { return name; }
    public String getSpec()     { return spec; }
    public int getStock()       { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return String.format("[%s] %s (규격: %s, 재고: %d)", sampleId, name, spec, stock);
    }
}
