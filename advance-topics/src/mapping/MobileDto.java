package mapping;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MobileDto implements Serializable{

	private static final long serialVersionUID = 7085917838565365505L;
	private String serviceProvider;
	private String type;
	private Long mobileNumber;
	
}
