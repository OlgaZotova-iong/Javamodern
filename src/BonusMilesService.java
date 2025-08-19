public class BonusMilesService {
    public int calculate(int ticketPrice) {

        // Определяем количество миль: 1 миля за каждые 20 рублей
        return ticketPrice / 20; // Дробные мили не начисляются
    }
}
