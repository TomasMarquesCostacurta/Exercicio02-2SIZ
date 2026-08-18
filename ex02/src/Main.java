public class Main {
    public static void main(String[] args) {

        Pets pet01 = new Pets();
        pet01.nome = "Bolt";
        pet01.especie = "vira-lata";
        pet01.raca = "cachorro";


        Clientes cliente01 = new Clientes();
        cliente01.nome = "Tomás";
        cliente01.animais.add(pet01);
        cliente01.telefone = "11995722306";

        Consulta consulta01 = new Consulta();
        consulta01.data = "11/08/2026";
        consulta01.diagnostico ="Super-cão";
        consulta01.pet = pet01;
        consulta01.tratamento = "Kriptonita";
        consulta01.veterinario = "Clark Kent";

        Historico historicoCliente01 = new Historico();
        historicoCliente01.consultas.add(consulta01);
        
    }
}