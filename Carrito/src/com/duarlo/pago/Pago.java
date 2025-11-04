package com.duarlo.pago;

public class Pago {

	private double lineaDeCredito;
	private String usuario;
	
	
	
	public void registroUsuario (String usuario, double lineaDeCredito) {
		this.setLineaDeCredito(lineaDeCredito);
		this.setUsuario(usuario);
	}



	public double getLineaDeCredito() {
		return lineaDeCredito;
	}



	public void setLineaDeCredito(double lineaDeCredito) {
		this.lineaDeCredito = lineaDeCredito;
	}



	public String getUsuario() {
		return usuario;
	}



	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	
}
