import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import ru.netology.javaqa.hw5_cycles.services.VacationService;

public class VacationServiceTest {

    @ParameterizedTest
    @CsvFileSource(files = "src/test/java/resources/vacation.csv")
    void shouldCalculateParam1(int expected, int income, int expenses, int threshold) {
        VacationService service = new VacationService();

        //int expected = 3;
        int actual = service.calculate(income, expenses, threshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }
}
