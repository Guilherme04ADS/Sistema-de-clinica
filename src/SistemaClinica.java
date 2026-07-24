import java.util.ArrayList;
import java.util.Scanner;

public class SistemaClinica {
    private ArrayList<Paciente> pacientes = new ArrayList<>();
    private ArrayList<Consulta> consultas = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int opcao;

    public void iniciar() {
        do {
            System.out.println("\n========= CLÍNICA =========");
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Listar pacientes");
            System.out.println("3 - Agendar consulta");
            System.out.println("4 - Listar consultas");
            System.out.println("5 - Buscar paciente");
            System.out.println("6 - Cancelar consulta");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarPaciente();
                    break;
                case 2:
                    listarPacientes();
                    break;
                case 3:
                    agendarConsulta();
                    break;
                case 4:
                    listarConsultas();
                    break;
                case 5:
                    buscarPaciente();
                    break;
                case 6:
                    cancelarConsulta();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção não encontrada.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private void cadastrarPaciente() {
        System.out.println("Digite o ID do paciente:");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (buscarPacientePorId(id) != null) {
            System.out.println("Já existe um paciente com esse ID.");
            return;
        }

        System.out.println("Digite o nome do paciente:");
        String nome = scanner.nextLine();

        if (nome.trim().isEmpty()) {
            System.out.println("Nome não pode ser vazio.");
            return;
        }

        System.out.println("Digite a idade do paciente:");
        int idade = scanner.nextInt();
        scanner.nextLine();

        if (idade < 0) {
            System.out.println("Idade não pode ser negativa.");
            return;
        }

        System.out.println("Digite o telefone do paciente:");
        String telefone = scanner.nextLine();

        Paciente novoPaciente = new Paciente(id, nome, idade, telefone);
        pacientes.add(novoPaciente);
        System.out.println("Paciente cadastrado com sucesso!");
    }

    private void listarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("Lista vazia de pacientes.");
            return;
        }
        System.out.println("Pacientes cadastrados:");
        for (Paciente p : pacientes) {
            System.out.println("ID: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Idade: " + p.getIdade());
            System.out.println("Telefone: " + p.getTelefone());
            System.out.println("----");
        }
    }

    private Paciente buscarPacientePorId(int id) {
        for (Paciente p : pacientes) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private void buscarPaciente() {
        System.out.println("Digite o ID do paciente:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Paciente paciente = buscarPacientePorId(id);
        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        System.out.println("ID: " + paciente.getId());
        System.out.println("Nome: " + paciente.getNome());
        System.out.println("Idade: " + paciente.getIdade());
        System.out.println("Telefone: " + paciente.getTelefone());
    }

    private void agendarConsulta() {
        System.out.println("Digite o ID da consulta:");
        int idConsulta = scanner.nextInt();
        scanner.nextLine();

        if (buscarConsultaPorId(idConsulta) != null) {
            System.out.println("Já existe uma consulta com esse ID.");
            return;
        }

        System.out.println("Digite o ID do paciente:");
        int idPaciente = scanner.nextInt();
        scanner.nextLine();

        Paciente paciente = buscarPacientePorId(idPaciente);
        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        System.out.println("Digite a especialidade:");
        String especialidade = scanner.nextLine();

        System.out.println("Digite a data (ex: 22/07/2026):");
        String data = scanner.nextLine();

        System.out.println("Digite a hora (ex: 14:30):");
        String hora = scanner.nextLine();

        for (Consulta c : consultas) {
            if (c.getPaciente().getId() == idPaciente
                    && c.getData().equals(data)
                    && c.getHora().equals(hora)) {
                System.out.println("Paciente já possui consulta nesse horário.");
                return;
            }
        }

        Consulta novaConsulta = new Consulta(idConsulta, paciente, especialidade, data, hora);
        consultas.add(novaConsulta);
        System.out.println("Consulta agendada com sucesso!");
    }

    private Consulta buscarConsultaPorId(int idConsulta) {
        for (Consulta c : consultas) {
            if (c.getIdConsulta() == idConsulta) {
                return c;
            }
        }
        return null;
    }

    private void listarConsultas() {
        if (consultas.isEmpty()) {
            System.out.println("Não há consultas agendadas.");
            return;
        }
        for (Consulta c : consultas) {
            System.out.println("Consulta: " + c.getIdConsulta());
            System.out.println("Paciente: " + c.getPaciente().getNome());
            System.out.println("Especialidade: " + c.getEspecialidade());
            System.out.println("Data: " + c.getData());
            System.out.println("Hora: " + c.getHora());
            System.out.println("----");
        }
    }

    private void cancelarConsulta() {
        System.out.println("Digite o ID da consulta:");
        int idConsulta = scanner.nextInt();
        scanner.nextLine();

        Consulta consulta = buscarConsultaPorId(idConsulta);
        if (consulta == null) {
            System.out.println("Consulta não encontrada.");
            return;
        }

        consultas.remove(consulta);
        System.out.println("Consulta cancelada com sucesso!");
    }
}