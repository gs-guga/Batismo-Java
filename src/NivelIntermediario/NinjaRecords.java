package NivelIntermediario;

public record NinjaRecords(String CPF, int ID) {

    public String mostrarCPF() {
        System.out.println("Mostrando CPF " + CPF);
        return CPF;
    }
    public int mostrarID() {
        System.out.println("Mostrando ID " + ID);
        return ID;
    }
}
