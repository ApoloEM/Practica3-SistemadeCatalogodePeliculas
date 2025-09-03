import java.util.ArrayList;

class Catalogo {
    private ArrayList<Pelicula> peliculas;
    
    public Catalogo() {
        peliculas = new ArrayList<Pelicula>();
    }
    
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }
    
    public String getPeliculas() {
        String resultado = "";
        for (int i = 0; i < peliculas.size(); i++) {
            resultado += peliculas.get(i).getInformacion() + "\n\n";
        }
        return resultado;
    }
    
    public void buscarPeliculaPorTitulo(String titulo) {
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).getTitulo().equals(titulo)) {
                System.out.println(peliculas.get(i).getInformacion());
                return;
            }
        }
        System.out.println("Película no encontrada");
    }
    
    public String toString() {
        return "Catálogo con " + peliculas.size() + " películas";
    }
}