public class Bathroom {
    private int size;
    private Tub t;

    public Bathroom(int size) {
        this.size = size;
        t = new Tub(3);
        t.setSize(12);
        t.setMaterial("Marmar");
    }

    public String getTubMaterial() {
        return t.getMaterial();
    }

    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }
}
