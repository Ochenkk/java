import java.util.Scanner;


interface Volume {
    double pi = 3.14; 
    void readdata();  
    void dispvolume(); 
}


class Sphere implements Volume {
    double radius, volume;

    public void readdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of Sphere: ");
        radius = sc.nextDouble();
    }

    public void dispvolume() {
        volume = (4.0 / 3.0) * pi * radius * radius * radius;
        System.out.println("Volume of Sphere = " + volume);
    }
}

class Cylinder implements Volume
 {
    double radius, height, volume;

    public void readdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of Cylinder: ");
        radius = sc.nextDouble();
        System.out.print("Enter height of Cylinder: ");
        height = sc.nextDouble();
    }

    public void dispvolume() {
        volume = pi * radius * radius * height;
        System.out.println("Volume of Cylinder = " + volume);
    }
}


class VolumeMainee {
    public static void main(String args[]) {
        Sphere s = new Sphere();
        Cylinder c = new Cylinder();

        s.readdata();
        s.dispvolume();

        c.readdata();
        c.dispvolume();
    }
}
