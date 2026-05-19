import org.springframework.Entity;

import lombok.Data;
import lombok.Getter;

@Entity
@Table(name="stock_price")
@Data
public class Stock {
    
    @Id
    @GeneratedValue
    private Long id;

    private String symbol;

    private Double price;

    private Long volume;

    private LocalDateTime timestamp;

}
