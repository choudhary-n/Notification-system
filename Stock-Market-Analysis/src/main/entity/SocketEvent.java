import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocketEvent {

    private String symbol;
    private Double price;
    private Long volume;
    private LocalDateTime timestamp;

}
