package com.animalslife;

import com.animalslife.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicação didática de gestão veterinária.
 * Os dados são mantidos em memória durante a execução.
 */
public class Main {
    private static final Scanner input = new Scanner(System.in);

    private static final List<Cliente> clientes = new ArrayList<>();
    private static final List<Animal> animais = new ArrayList<>();
    private static final List<Veterinario> veterinarios = new ArrayList<>();
    private static final List<Agendamento> agendamentos = new ArrayList<>();
    private static final List<Consulta> consultas = new ArrayList<>();
    private static final List<VacinaAplicada> vacinas = new ArrayList<>();
    private static final List<Pagamento> pagamentos = new ArrayList<>();

    private static int clienteSeq = 1, animalSeq = 1, veterinarioSeq = 1;
    private static int agendamentoSeq = 1, consultaSeq = 1, vacinaSeq = 1, pagamentoSeq = 1;

    public static void main(String[] args) {
        int opcao;
        do {
            menu();
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> cadastrarAnimal();
                case 3 -> cadastrarVeterinario();
                case 4 -> criarAgendamento();
                case 5 -> registrarConsulta();
                case 6 -> registrarVacina();
                case 7 -> registrarPagamento();
                case 8 -> listarRegistros();
                case 0 -> System.out.println("Sistema encerrado. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        input.close();
    }

    private static void menu() {
        System.out.println("\n========================================");
        System.out.println("       ANIMALS LIFE - CLÍNICA VETERINÁRIA");
        System.out.println("========================================");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar animal");
        System.out.println("3 - Cadastrar veterinário");
        System.out.println("4 - Criar agendamento");
        System.out.println("5 - Registrar consulta");
        System.out.println("6 - Registrar vacina aplicada");
        System.out.println("7 - Registrar pagamento");
        System.out.println("8 - Listar registros");
        System.out.println("0 - Sair");
    }

    private static void cadastrarCliente() {
        System.out.println("\n--- Novo cliente ---");
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("E-mail: ");
        String endereco = lerTexto("Endereço: ");

        clientes.add(new Cliente(clienteSeq++, nome, cpf, telefone, email, endereco));
        System.out.println("Cliente cadastrado.");
    }

    private static void cadastrarAnimal() {
        if (clientes.isEmpty()) {
            System.out.println("Cadastre um cliente antes de cadastrar um animal.");
            return;
        }
        listar("CLIENTES", clientes);
        int clienteId = lerInt("ID do responsável: ");
        if (buscarCliente(clienteId) == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        String nome = lerTexto("Nome do animal: ");
        String especie = lerTexto("Espécie: ");
        String raca = lerTexto("Raça: ");
        LocalDate nascimento = lerData("Data de nascimento (AAAA-MM-DD): ");
        String sexo = lerTexto("Sexo: ");

        animais.add(new Animal(animalSeq++, clienteId, nome, especie, raca, nascimento, sexo));
        System.out.println("Animal cadastrado.");
    }

    private static void cadastrarVeterinario() {
        String nome = lerTexto("Nome do veterinário: ");
        String crmv = lerTexto("CRMV: ");
        String especialidade = lerTexto("Especialidade: ");
        String telefone = lerTexto("Telefone: ");
        veterinarios.add(new Veterinario(veterinarioSeq++, nome, crmv, especialidade, telefone));
        System.out.println("Veterinário cadastrado.");
    }

    private static void criarAgendamento() {
        if (animais.isEmpty() || veterinarios.isEmpty()) {
            System.out.println("Cadastre pelo menos um animal e um veterinário primeiro.");
            return;
        }
        listar("ANIMAIS", animais);
        int animalId = lerInt("ID do animal: ");
        if (buscarAnimal(animalId) == null) {
            System.out.println("Animal não encontrado.");
            return;
        }

        listar("VETERINÁRIOS", veterinarios);
        int veterinarioId = lerInt("ID do veterinário: ");
        if (buscarVeterinario(veterinarioId) == null) {
            System.out.println("Veterinário não encontrado.");
            return;
        }

        LocalDate data = lerData("Data (AAAA-MM-DD): ");
        LocalTime horario = lerHorario("Horário (HH:MM): ");

        boolean ocupado = agendamentos.stream().anyMatch(a ->
                a.getVeterinarioId() == veterinarioId
                && a.getData().equals(data)
                && a.getHorario().equals(horario)
                && !a.getStatus().equals("CANCELADO"));

        if (ocupado) {
            System.out.println("Este veterinário já possui agendamento nesse horário.");
            return;
        }

        agendamentos.add(new Agendamento(agendamentoSeq++, animalId, veterinarioId,
                data, horario, "AGENDADO"));
        System.out.println("Agendamento criado.");
    }

    private static void registrarConsulta() {
        listar("AGENDAMENTOS", agendamentos);
        int agendamentoId = lerInt("ID do agendamento realizado: ");
        Agendamento agendamento = buscarAgendamento(agendamentoId);

        if (agendamento == null) {
            System.out.println("Agendamento não encontrado.");
            return;
        }
        if (!agendamento.getStatus().equals("AGENDADO")) {
            System.out.println("Somente agendamentos com status AGENDADO podem gerar consulta.");
            return;
        }
        if (buscarConsultaPorAgendamento(agendamentoId) != null) {
            System.out.println("Este agendamento já possui uma consulta.");
            return;
        }

        String sintomas = lerTexto("Sintomas: ");
        String diagnostico = lerTexto("Diagnóstico: ");
        String tratamento = lerTexto("Tratamento: ");
        String observacoes = lerTexto("Observações: ");

        consultas.add(new Consulta(consultaSeq++, agendamentoId, LocalDate.now(),
                sintomas, diagnostico, tratamento, observacoes));
        agendamento.setStatus("CONCLUIDO");
        System.out.println("Consulta registrada. O atendimento clínico foi armazenado na própria consulta.");
    }

    private static void registrarVacina() {
        if (animais.isEmpty()) {
            System.out.println("Cadastre um animal primeiro.");
            return;
        }
        listar("ANIMAIS", animais);
        int animalId = lerInt("ID do animal: ");
        if (buscarAnimal(animalId) == null) {
            System.out.println("Animal não encontrado.");
            return;
        }

        String nomeVacina = lerTexto("Nome da vacina: ");
        LocalDate aplicacao = lerData("Data da aplicação (AAAA-MM-DD): ");
        LocalDate proximaDose = lerDataOpcional("Próxima dose (AAAA-MM-DD ou Enter para deixar vazio): ");
        String observacao = lerTexto("Observação: ");

        vacinas.add(new VacinaAplicada(vacinaSeq++, animalId, nomeVacina,
                aplicacao, proximaDose, observacao));
        System.out.println("Vacina registrada.");
    }

    private static void registrarPagamento() {
        listar("CONSULTAS", consultas);
        int consultaId = lerInt("ID da consulta: ");
        if (buscarConsulta(consultaId) == null) {
            System.out.println("Consulta não encontrada.");
            return;
        }
        if (buscarPagamentoPorConsulta(consultaId) != null) {
            System.out.println("Esta consulta já possui um pagamento registrado.");
            return;
        }

        double valor = lerDouble("Valor: R$ ");
        if (valor <= 0) {
            System.out.println("O valor deve ser maior que zero.");
            return;
        }
        String forma = lerTexto("Forma de pagamento (PIX, dinheiro, cartão): ");
        String status = lerTexto("Status (PAGO ou PENDENTE): ").toUpperCase();

        if (!status.equals("PAGO") && !status.equals("PENDENTE")) {
            System.out.println("Status inválido. Use PAGO ou PENDENTE.");
            return;
        }

        pagamentos.add(new Pagamento(pagamentoSeq++, consultaId, valor,
                LocalDate.now(), forma, status));
        System.out.println("Pagamento registrado.");
    }

    private static void listarRegistros() {
        System.out.println("\n1- Clientes  2- Animais  3- Veterinários  4- Agendamentos");
        System.out.println("5- Consultas  6- Vacinas aplicadas  7- Pagamentos");
        int opcao = lerInt("Escolha: ");
        switch (opcao) {
            case 1 -> listar("CLIENTES", clientes);
            case 2 -> listar("ANIMAIS", animais);
            case 3 -> listar("VETERINÁRIOS", veterinarios);
            case 4 -> listar("AGENDAMENTOS", agendamentos);
            case 5 -> listar("CONSULTAS", consultas);
            case 6 -> listar("VACINAS APLICADAS", vacinas);
            case 7 -> listar("PAGAMENTOS", pagamentos);
            default -> System.out.println("Opção inválida.");
        }
    }

    private static <T> void listar(String titulo, List<T> dados) {
        System.out.println("\n--- " + titulo + " ---");
        if (dados.isEmpty()) {
            System.out.println("Nenhum registro cadastrado.");
            return;
        }
        for (T dado : dados) System.out.println(dado);
    }

    private static Cliente buscarCliente(int id) {
        for (Cliente c : clientes) if (c.getId() == id) return c;
        return null;
    }
    private static Animal buscarAnimal(int id) {
        for (Animal a : animais) if (a.getId() == id) return a;
        return null;
    }
    private static Veterinario buscarVeterinario(int id) {
        for (Veterinario v : veterinarios) if (v.getId() == id) return v;
        return null;
    }
    private static Agendamento buscarAgendamento(int id) {
        for (Agendamento a : agendamentos) if (a.getId() == id) return a;
        return null;
    }
    private static Consulta buscarConsulta(int id) {
        for (Consulta c : consultas) if (c.getId() == id) return c;
        return null;
    }
    private static Consulta buscarConsultaPorAgendamento(int agendamentoId) {
        for (Consulta c : consultas) if (c.getAgendamentoId() == agendamentoId) return c;
        return null;
    }
    private static Pagamento buscarPagamentoPorConsulta(int consultaId) {
        for (Pagamento p : pagamentos) if (p.getConsultaId() == consultaId) return p;
        return null;
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return input.nextLine().trim();
    }
    private static int lerInt(String mensagem) {
        while (true) {
            try { return Integer.parseInt(lerTexto(mensagem)); }
            catch (NumberFormatException e) { System.out.println("Digite um número inteiro válido."); }
        }
    }
    private static double lerDouble(String mensagem) {
        while (true) {
            try { return Double.parseDouble(lerTexto(mensagem).replace(",", ".")); }
            catch (NumberFormatException e) { System.out.println("Digite um valor válido."); }
        }
    }
    private static LocalDate lerData(String mensagem) {
        while (true) {
            try { return LocalDate.parse(lerTexto(mensagem)); }
            catch (DateTimeParseException e) { System.out.println("Data inválida. Exemplo: 2026-12-10."); }
        }
    }
    private static LocalDate lerDataOpcional(String mensagem) {
        while (true) {
            String valor = lerTexto(mensagem);
            if (valor.isBlank()) return null;
            try { return LocalDate.parse(valor); }
            catch (DateTimeParseException e) { System.out.println("Data inválida. Exemplo: 2026-12-10."); }
        }
    }
    private static LocalTime lerHorario(String mensagem) {
        while (true) {
            try { return LocalTime.parse(lerTexto(mensagem)); }
            catch (DateTimeParseException e) { System.out.println("Horário inválido. Exemplo: 14:30."); }
        }
    }
}
