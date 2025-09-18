import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder


public class Provincia {
    private String nombre;
    private Pais pais;
    private Long id;
}
