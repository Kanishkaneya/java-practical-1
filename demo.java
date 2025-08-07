public class Demo {
    int value;

    Demo(int value) {
        this.value = value;
    }

    public static void main(String[] args) {
        Demo obj = new Demo(10);

        // Printing object - shows class name + hashcode in hex
        System.out.println("Object reference: " + obj);

        // Getting the identity hash code (int)
        int address = System.identityHashCode(obj);
        System.out.println("System identity hash code: " + address);

        // Converting to hex (like memory address)
        System.out.println("Address in hex: 0x" + Integer.toHexString(address));
    }
}
