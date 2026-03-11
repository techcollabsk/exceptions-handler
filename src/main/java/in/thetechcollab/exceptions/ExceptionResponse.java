package in.thetechcollab.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExceptionResponse {

	private int status;
	private String error;
	private String message;
	private String path;
	private String code;
	private String type;
	private List<String> errors;
	
	public ExceptionResponse(int status, String error, String message, String path, String code, String type) {
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
		this.code = code;
		this.type = type;
	}

}
