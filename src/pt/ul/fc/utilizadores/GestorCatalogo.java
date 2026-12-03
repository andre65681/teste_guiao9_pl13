package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorCatalogo {

    public static void formatarArmazem() {
        System.out.println("A formatar armazém");
        exportarCambio();
    }

    public static void exportarCambio() {
        System.out.println("A exportar câmbio");
        escreverLote();
    }

    public static void escreverLote() {
        System.out.println("A escrever lote");
    }

    public static void guardarPerfil() {
        // isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A guardar perfil");
    }
}
