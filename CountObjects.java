class Sample {
    static int count = 0; // static variable to count objects
    Sample() {
        count = count + 1; // increment when object created
    }

    void display() {
        System.out.println("Object number: " + count);
    }
}

class CountObjects {
    public static void main(String args[]) {
        Sample s1 = new Sample();
        Sample s2 = new Sample();
        Sample s3 = new Sample();

        System.out.println("Total number of objects created = " + Sample.count);
    }
}
