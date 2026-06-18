package analisador.model;

public class Token {
	
	private String value;
	private TokenType type;
	
	public Token(String value, TokenType type) {
		setValue(value);
		setType(type);
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public TokenType getType() {
		return type;
	}

	public void setType(TokenType type) {
		this.type = type;
	}

	@Override
	public String toString() {
		return "Token [value=" + value + ", type=" + type + "]";
	}
	
}
