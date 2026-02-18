package digital_inovation_one_gof_singleton;

public class SingletonLazy {
	private static SingletonLazy instancia;
	
	private SingletonLazy() {
		super();
	}
	
	public static SingletonLazy getInstancia () {
		if (instancia == null) {
			instancia = new SingletonLazy();
			
		}
		
		return instancia;
	}
	
	

}
