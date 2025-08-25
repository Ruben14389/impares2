package EliminarImpares;

import java.util.ArrayList;
import java.util.List;

public class EliminarImpares {
    public List<Integer> process(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        for (int n : numbers) {
            if (n % 2 == 0) {
                result.add(n);
            }
        }
        return result;
    }
}
