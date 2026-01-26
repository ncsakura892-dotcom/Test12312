import java.util.Arrays;
import java.util.Objects;

public class CarServiceImpl implements Crud {

                                          // TODO  CRUD


                                          //  TODO  БАЗА
    Car[] cars = new Car[5];

    int count = 0;

                                       // TODO Бул метод базага кошуп берет

    @Override
    public String createCar(Car car) {
        cars[count++] =  car;
        return "СAR ийгиликтуу кошулду ";
    }


                                      //  TODO getCarBiId   базанын ичинен алып чыгып берет

    @Override
    public Car getCarBiId(long id) {
        try {
            if (id < 0 || id == 0) {
                throw new RuntimeException("id терс сан болбош керке");
            }
            for (Car car : cars) {
                if (car.getId() == id) {
                    return car;
                }
            }
            throw new RuntimeException("Мындай ID менен Car  табылган жок");

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
                                                  // TODO   бул базадагы бардык данныйларды алып чыгып берет

    @Override
    public Car[] getAllCars() {
        return cars;
    }

                                                           //  TODO Бул метод  данныйды озгортуп берет
    @Override
    public String updateCar(Long id, Car car) {
        try {
            if (id < 0 || id == 0) {
                throw new RuntimeException("id терс сан болбош керке");
            }
            for (Car car1 : cars) {
                if (Objects.equals(car1.getId(), id)) {
                    Car oldcar1 = getCarBiId(id);
                    oldcar1.setName(car.getName());
                    oldcar1.setModel(car.getModel());
                    oldcar1.setPrice(car.getPrice());
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return "Мындай  ID жок";
    }


                                                   // TODO  Бул базадагы ID очуруп берет

    @Override
    public String deleteCarBiId(Long id) {


        int deleteIndex = -1;

        for (int i = 0; i < count; i++) {
            if (cars[i] != null && cars[i].getId().equals(id)) {
                deleteIndex = i;
                break;
            }
        }

        if (deleteIndex == -1) {
            System.out.println("Мындай ID  жок");
        }

        for (int i = deleteIndex; i < count - 1; i++) {
            cars[i] = cars[i + 1];
        }

        cars[--count] = null;
        return "CAR  очту";
    }

}