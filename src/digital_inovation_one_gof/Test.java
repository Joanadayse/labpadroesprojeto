package digital_inovation_one_gof;

import digital_inovation_one_gof_singleton.SingletonEager;
import digital_inovation_one_gof_singleton.SingletonLazerHolder;
import digital_inovation_one_gof_singleton.SingletonLazy;
import digital_inovation_one_gof_strategy.Comportamento;
import digital_inovation_one_gof_strategy.ComportamentoAgressivo;
import digital_inovation_one_gof_strategy.ComportamentoDefensivo;
import digital_inovation_one_gof_strategy.ComportamentoNormal;
import digital_inovation_one_gof_strategy.Robo;
import facade.Facade;

public class Test {
	
	//Singleton
	
	public static void main(String [] args) {
	SingletonLazy lazy = SingletonLazy.getInstancia();
	System.out.println(lazy);
	lazy= SingletonLazy.getInstancia();
	System.out.println(lazy);
	
	
	SingletonEager  eager = SingletonEager.getInstancia();
    System.out.println(eager);
    eager = SingletonEager.getInstancia();
    System.out.println(eager);
    

    SingletonLazerHolder  lazyHolder = SingletonLazerHolder.getInstancia();
    System.out.println(lazyHolder);
    lazyHolder = SingletonLazerHolder.getInstancia();
    System.out.println(lazyHolder);
    
    
    //Strategy
    
    
    Comportamento normal = new ComportamentoNormal();
    Comportamento defensivo = new ComportamentoDefensivo();
    Comportamento agressivo = new ComportamentoAgressivo();
    
    
    Robo robo = new Robo();
    
    robo.setComportamento(normal);
    robo.mover();
    robo.mover();
    
    
    
    robo.setComportamento(agressivo);
    robo.mover();
    robo.mover();
    
    robo.setComportamento(defensivo);
    robo.mover();
    robo.mover();
    
    
    //Facade
    
    Facade facade = new Facade();
    facade.migrarCliente("Joana", "65036560");
    
    
    

	
	
	
	}

}
