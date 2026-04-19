package epsi;

import java.util.List;

public class CalculatorService {
    public int add(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
