package constructorProject;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Writer {
	private String song;
	private Double ammount;
	
	public Writer (Writer write) {
		this.song = write.song;
		this.ammount = write.ammount;
	}

}
