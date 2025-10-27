
package control;

import java.util.ArrayList;
import modelo.Usuario;                                                                                              
public class CtrlUsuario {
    private ArrayList<Usuario> lista = new ArrayList<>();

    // ✅ ESTE MÉTODO FALTABA
    public void agregar(Usuario u) {
        lista.add(u);
    }

    public Usuario login(String usuario, String clave) {
        for (Usuario u : lista) {
            if (u.getUsuario().equalsIgnoreCase(usuario) && 
                u.getClave().equals(clave)) {
                return u;
            }
        }
        return null;
    }

    public ArrayList<Usuario> listar() {
        return lista;
    }
}
