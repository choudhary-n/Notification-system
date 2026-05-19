import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/v1")
public class StockController {

    @Autowired
    StockRepository stockRepository;

    @GetMapping
    public List<StockEntity> getStocks() {

        return stockRepository.findAll();
}
