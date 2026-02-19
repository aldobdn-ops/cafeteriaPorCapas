package main;
import ObjectFactory.ObjectBuilder;
import controller.controller;

public class Main {
/**
 * Clase main con funcion de lanzador de la app, solo unica factoria de objetos
 * con la que se gestionaran los objetos y un objeto controlador ya que contiene el metodo
 * que inicia el programa.
 * @param args
 */
	public static final void main(String[] args) {
		
		ObjectBuilder objectBuilder= new ObjectBuilder();
		controller mainController=objectBuilder.getController(objectBuilder);
		mainController.execute();	
	}
}
