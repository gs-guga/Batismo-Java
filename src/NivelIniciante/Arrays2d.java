package NivelIniciante;

public class Arrays2d {
    static void main() {
        String[][] aldeias = new String[3][3];

        aldeias[0][0] = "folha";
        aldeias[0][1] = "sasuke";
        aldeias[0][2] = "sakura";

        aldeias[1][0] = "areia";
        aldeias[1][1] = "gaara";
        aldeias[1][2] = "temari";

        aldeias[2][0] = "nevoa";
        aldeias[2][1] = "zabuza";
        aldeias[2][2] = "haku";

        for (int i = 0; i < aldeias.length; i++) {
            System.out.println("Aldeia da: " + aldeias[i][0] + "  ninja1: " + aldeias[i][1] + "  ninja2: " + aldeias[i][2]);
        }

    }
}
