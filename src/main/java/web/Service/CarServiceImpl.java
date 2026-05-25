package web.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars;

    public CarServiceImpl(){
        cars = new ArrayList<>();
        cars.add(new Car("Toyota","Camry",2020));
        cars.add(new Car("BMW","X6",2024));
        cars.add(new Car("Mercedes","C-class",2008));
        cars.add(new Car("Audi","Q5",1999));
        cars.add(new Car("Cherry","Arizzo",2000));
    }

    public List<Car> getCars(int count){
        if(count>=5 || count <= 0){
            return new ArrayList<>(cars);
        }
        return new ArrayList<>(cars.subList(0,count));
    }
}
