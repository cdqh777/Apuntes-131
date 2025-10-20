//Lic Aruquipa Marcelo
public class LD_NormalProy extends ListaDobleProy{
	public LD_NormalProy() {
		super();
	}
	boolean esVacia() {
		if(this.P == null)
			return true;
		return false;
	}
	int nroNodos() {
		int c = 0;
		NodoProy R = this.P;
		while(R != null) {
			c++;
			R = R.getSig();
		}
		return c;
	}
	void adiPrimero(Proyecto z){
		NodoProy nuevo = new NodoProy();
		nuevo.setProy(z);
		if(esVacia())
			P = nuevo;
		else {
			nuevo.setSig(P);
			P.setAnt(nuevo);
			P = nuevo;
		}
	}
	void mostrar() {
		NodoProy R = P;
		while(R != null) {
			R.getProy().mostrar();
			R = R.getSig();
		}
	}
	void adiFinal(Proyecto z) {
		NodoProy nuevo =  new NodoProy();
		nuevo.setProy(z);
		if(esVacia())
			P = nuevo;
		else {
			NodoProy R = P;
			while(R.getSig() != null) {
				R = R.getSig();
			}
			R.setSig(nuevo);
			nuevo.setAnt(R);
		}
	}
	
	NodoProy eliPrimero() {
		NodoProy x = new NodoProy();
		if(!esVacia()) {
			if(nroNodos() == 1) {
				x = P;
				P = null;
			}else {
				x = P;
				P = P.getSig();
				P.setAnt(null);
				x.setSig(null);
			}
		}
		return x;
	}
	
	NodoProy eliFinal() {
		NodoProy x = new NodoProy();
		if(!esVacia()) {
			if(nroNodos() == 1) {
				x = P;
				P = null;
			}else {
				NodoProy R = P;
				while(R.getSig() != null) {
					R = R.getSig();
				}
				x = R;
				NodoProy aux = R.getAnt();
				aux.setSig(null);
				x.setAnt(null);
			}
		}
		return x;
	}
	
	void leer1(int n) {
		for (int i = 1; i <= n; i++) {
			Proyecto z = new Proyecto();
			z.leer();
			adiPrimero(z);
		}
	}
	
	void leer2(int n) {
		for (int i = 1; i <= n; i++) {
			Proyecto z = new Proyecto();
			z.leer();
			adiFinal(z);
		}
	}
	
	public boolean buscarProyectoPorTitulo(String tituloBuscado) {
	    NodoProy R = this.P;
	    while(R != null) {
	        if(R.getProy().getTitulo().equals(tituloBuscado)) {
	            return true;
	        }
	        R = R.getSig();
	    }
	    return false;
	}
	
	public void mostrarProyectosPorIntegrante(String nombreIntegrante) {
	    NodoProy R = this.P;
	    boolean encontrado = false;
	    
	    while(R != null) {
	        Proyecto proyecto = R.getProy();
	        if(proyecto.getNom1().equals(nombreIntegrante) || 
	           proyecto.getNom2().equals(nombreIntegrante)) {
	            System.out.println("Proyecto: " + proyecto.getTitulo());
	            encontrado = true;
	        }
	        R = R.getSig();
	    }
	    
	    if(!encontrado) {
	        System.out.println("No se encontraron proyectos para el integrante: " + nombreIntegrante);
	    }
	}

	public boolean eliminarProyectoPorTitulo(String tituloEliminar) {
	    if(esVacia()) {
	        return false;
	    }
 	    NodoProy R = this.P;
	    while(R != null) {
	        if(R.getProy().getTitulo().equals(tituloEliminar)) {
	            if(R == this.P) {
	                eliPrimero();
	                return true;
	            }
	            else if(R.getSig() == null) {
	                eliFinal();
	                return true;
	            }
	            else {
	                NodoProy anterior = R.getAnt();
	                NodoProy siguiente = R.getSig();
	                
	                anterior.setSig(siguiente);
	                siguiente.setAnt(anterior);
	                
	                R.setAnt(null);
	                R.setSig(null);
	                return true;
	            }
	        }
	        R = R.getSig();
	    }
	    return false;
	}
}
