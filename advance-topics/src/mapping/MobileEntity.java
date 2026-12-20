package mapping;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MobileEntity {

	
	private String serviceProvider;
	private String type;
	private Long mobileNumber;
}
