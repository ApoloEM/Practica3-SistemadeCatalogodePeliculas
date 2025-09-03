class Pelicula {
    private String titulo;
    private String director;
    private int añoEstreno;
    private String genero;
    private int duracion;
    
    public Pelicula(String titulo, String director, int añoEstreno, String genero, int duracion) {
        this.titulo = titulo;
        this.director = director;
        this.añoEstreno = añoEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }
    
    public String getInformacion() {
        return "Título: " + titulo + 
               "\nDirector: " + director + 
               "\nAño de Estreno: " + añoEstreno + 
               "\nGénero: " + genero + 
               "\nDuración: " + duracion + " minutos";
    }
    
    public boolean esClasica() {
        return (2025 - añoEstreno) > 25;
    }
    
    public String toString() {
        return titulo + " (" + añoEstreno + ") - " + director;
    }
    
    public String getTitulo() {
        return titulo;
    }
}