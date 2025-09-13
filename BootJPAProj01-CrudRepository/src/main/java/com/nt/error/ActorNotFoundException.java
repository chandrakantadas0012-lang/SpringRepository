package com.nt.error;

@SuppressWarnings("serial")
public class ActorNotFoundException extends RuntimeException {
	public ActorNotFoundException() {
		super();
	}
	public ActorNotFoundException(String msg) {
		super(msg);
	}
}
