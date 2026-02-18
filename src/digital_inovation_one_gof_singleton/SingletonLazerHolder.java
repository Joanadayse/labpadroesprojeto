package digital_inovation_one_gof_singleton;

public class SingletonLazerHolder {
	
	private static class InstanceHolder {
	  public static SingletonLazerHolder instancia = new SingletonLazerHolder();
	}
	
	private SingletonLazerHolder() {
		super();
	}
	
	public static SingletonLazerHolder getInstancia () {
		
		return InstanceHolder.instancia;
	}
	
	

}
