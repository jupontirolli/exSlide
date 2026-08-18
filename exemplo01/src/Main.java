import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        //criando pet
        Pet pet1 = new Pet();
        pet1.nome ="Bolacha";
        pet1.especie = "Cachorro";
        pet1.raca = "Shitzu";

        //criando o cliente
        Cliente cliente1 = new Cliente();
        cliente1.nome = "Júlia";
        cliente1.telefone = 1194335399;
        cliente1.pets.add(pet1);

        //criando consulta
        Consulta consulta1 = new Consulta();
        consulta1.pet = pet1;
        consulta1.veterinario = "Carlos";
        consulta1.diagnostico = "Gripe";
        consulta1.tratamento = "Remédio";
        LocalDate data = LocalDate.of(2026, 5, 5);
        consulta1.data = data;

        System.out.println(consulta1.data);


    }
}
