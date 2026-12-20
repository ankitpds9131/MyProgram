package mapping;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressEntity {

	private String city;
	private Integer pinCode;
	private List<MobileEntity> mobiles;
	
}
