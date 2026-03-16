package modelo;

import java.util.ArrayList;

public class Video {

    private String titulo;
    private String descripcion;
    private Usuario autor;
    private ArrayList<Comentario> comentarios;

        public Video(String titulo, String descripcion, Usuario autor) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.autor = autor;
            this.comentarios=new ArrayList<>();
        }
public void agregarComentario(Comentario comentario) {
    comentarios.add(comentario);
}

public String getTitulo() {
    return titulo;
}

public String getDescripcion() {
    return descripcion;
}

public Usuario getAutor() {
    return autor;
}

public ArrayList<Comentario> getComentarios() {
    return comentarios;
}
}
 

