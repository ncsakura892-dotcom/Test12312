import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public interface Crud {

    String createCar(Car car);

    Car getCarBiId(long id);

    Car[] getAllCars();

    String updateCar(Long id, Car newcar);

    String deleteCarBiId(Long id);


    //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
    // click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//    class Main {
//        public static void main(String[] args) {
//
//
//            Crud crud = new CarServiceImpl();
//
//            boolean isTrue = true;
//            while (isTrue) {
//                System.out.println("""
//                        1. create car
//                        2.get all car
//                        3.get bi id
//                        4.update car
//                        5.delete car
//                        """);
//
//                System.out.println("");
//                int choice = new Scanner(System.in).nextInt();
//                switch (choice) {
//                    case 1: {
//                        // жаны обьект туздук
//                        Car car = new Car();
//                        //  обьект толтурдук
//                        System.out.println("Write id: ");
//                        car.setId(new Scanner(System.in).nextLong());
//                        System.out.println("Write name: ");
//                        car.setName(new Scanner(System.in).nextLine());
//                        System.out.println("Write Model : ");
//                        car.setModel(new Scanner(System.in).nextLine());
//                        System.out.println("Write Price: ");
//                        car.setPrice(new Scanner(System.in).nextLong());
//                        System.out.println("Write IssuedDate : ");
//                        car.setIssuedDate(LocalDate.parse(new Scanner(System.in).nextLine()));
//                        System.out.println("Write  CarType:");
//                        car.getCarType();
//                        CarType.valueOf(new Scanner(System.in).nextLine());
//                        System.out.println(crud.createCar(car));
//
//
//                    }
//                    break;
//
//                    case 2: {
//                        System.out.println(Arrays.toString(crud.getAllCars()));
//                    }
//                    break;
//
//                    case 3: {
//                        System.out.println("Izdesh kerek bolgon id jaz:");
//                        System.out.println(crud.getCarBiId(new Scanner(System.in).nextLong()));
//                    }
//                    break;
//
//                    case 4: {
//                        Car car1 = new Car();
//                        System.out.println("Кайсыл id Өзгөртөсүн ");
//                        long id = new Scanner(System.in).nextLong();
//                        System.out.println("Write name:");
//                        car1.setName(new Scanner(System.in).nextLine());
//                        System.out.println("Write  Model:");
//                        car1.setModel(new Scanner(System.in).nextLine());
//
//                        System.out.println(crud.updateCar(id, car1));
//
//                    }
//                    break;
//                    case 5: {
//                        System.out.println("Очуруло турган ID  танда");
//                        long id = new Scanner(System.in).nextLong();
//                        System.out.println(crud.deleteCarBiId(id));
//
//                    }
//                    break;
//                    case 6: {
//                        isTrue = false;
//                    }
//
//                }
//
//            }
//        }
//    }
}
