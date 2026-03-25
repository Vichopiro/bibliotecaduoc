package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LibroRepository {
    private List<Libro> listaLibros = new ArrayList<>();
    public List<Libro> obteneLibros() {
        return listaLibros;
    }

    public Libro buscarPorId(int id){
        for (Libro libro : listaLibros){
            if (libro.getId()== id){
                return libro;
            }
        }
        return null;
    }

    public Libro buscarPorIsbn(String isbn){
        for (Libro libro : listaLibros){
            if (libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }

    public Libro guardar(Libro lib){
        listaLibros.add(lib);
        return lib;
    }

    public Libro actulizar(Libro lib){
        int id = 0;
        int idPosicion = 0;
        for (int i = 0; i <listaLibros.size(); i++){
            if (listaLibros.get(i).getId() -- lib.getId()){
                id = lib.getId();
                idPosicion = i;
            }
        }
    }
    Libro libro = new Libro();
    libro1.setId(id);
    libro1.setTitulo(lib.getTitulo());
    libro1.setAutor(lib.getAutor());
    libro1.setFechaPublicacion(lib.getFechaPublicacion());
    libro1.setEditorial(lib.getEditoriar());
    libro1.setIsbn(lib.getIsbn)

}
