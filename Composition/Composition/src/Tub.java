public class Tub {

    private int size;
    private String material;
    private Bubble b;


    public Tub(int size) {
        this.size = size;
        b = new Bubble();
        b.setColor("Blue");
        b.setRadius(3);
    }

    public String getBubbleColor() {
        return b.getColor();
    }

    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }

    public String getMaterial() {
        return  material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
