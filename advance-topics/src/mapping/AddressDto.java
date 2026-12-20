package mapping;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressDto implements Serializable{

	private static final long serialVersionUID = -1359239618173574106L;
	private String city;
	private Integer pinCode;
	private List<MobileDto> mobiles;
	
	
}
