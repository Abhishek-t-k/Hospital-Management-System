package jsp.springboot.exception;

public class StatusCompletedException extends RuntimeException {
	public StatusCompletedException(String msg) {
		super(msg);
	}

}
