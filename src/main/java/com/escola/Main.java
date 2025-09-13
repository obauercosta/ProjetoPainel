package com.escola;

import com.escola.model.Aluno;
import com.escola.model.Curso;
import com.escola.service.CadastroService;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static CadastroService service = new CadastroService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            try {
                exibirMenuPrincipal();
                int opcao = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer
                
                switch (opcao) {
                    case 1:
                        menuCursos();
                        break;
                    case 2:
                        menuAlunos();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        return;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                scanner.nextLine(); // Limpar o buffer em caso de erro
            }
        }
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE CADASTRO DE ALUNOS E CURSOS ===");
        System.out.println("1 - Gerenciar Cursos");
        System.out.println("2 - Gerenciar Alunos");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void menuCursos() throws SQLException {
        while (true) {
            System.out.println("\n=== GERENCIAMENTO DE CURSOS ===");
            System.out.println("1 - Cadastrar novo curso");
            System.out.println("2 - Buscar curso por ID");
            System.out.println("3 - Atualizar curso");
            System.out.println("4 - Excluir curso");
            System.out.println("5 - Listar todos os cursos");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarCurso();
                    break;
                case 2:
                    buscarCurso();
                    break;
                case 3:
                    atualizarCurso();
                    break;
                case 4:
                    excluirCurso();
                    break;
                case 5:
                    listarCursos();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private static void menuAlunos() throws SQLException {
        while (true) {
            System.out.println("\n=== GERENCIAMENTO DE ALUNOS ===");
            System.out.println("1 - Cadastrar novo aluno");
            System.out.println("2 - Buscar aluno por ID");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Excluir aluno");
            System.out.println("5 - Listar todos os alunos");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    buscarAluno();
                    break;
                case 3:
                    atualizarAluno();
                    break;
                case 4:
                    excluirAluno();
                    break;
                case 5:
                    listarAlunos();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    // Métodos para operações com Cursos
    private static void cadastrarCurso() throws SQLException {
        System.out.println("\n=== CADASTRAR NOVO CURSO ===");
        
        System.out.print("Nome do curso: ");
        String nome = scanner.nextLine();
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Carga horária: ");
        int cargaHoraria = scanner.nextInt();
        
        Curso curso = new Curso();
        curso.setNome(nome);
        curso.setDescricao(descricao);
        curso.setCargaHoraria(cargaHoraria);
        
        service.cadastrarCurso(curso);
        System.out.println("Curso cadastrado com sucesso! ID: " + curso.getId());
    }
    
    private static void buscarCurso() throws SQLException {
        System.out.print("\nDigite o ID do curso: ");
        int id = scanner.nextInt();
        
        Curso curso = service.buscarCursoPorId(id);
        if (curso != null) {
            System.out.println(curso);
        } else {
            System.out.println("Curso não encontrado!");
        }
    }
    
    private static void atualizarCurso() throws SQLException {
        System.out.print("\nDigite o ID do curso que deseja atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        Curso curso = service.buscarCursoPorId(id);
        if (curso == null) {
            System.out.println("Curso não encontrado!");
            return;
        }
        
        System.out.print("Novo nome do curso (atual: " + curso.getNome() + "): ");
        String nome = scanner.nextLine();
        
        System.out.print("Nova descrição (atual: " + curso.getDescricao() + "): ");
        String descricao = scanner.nextLine();
        
        System.out.print("Nova carga horária (atual: " + curso.getCargaHoraria() + "): ");
        int cargaHoraria = scanner.nextInt();
        
        curso.setNome(nome);
        curso.setDescricao(descricao);
        curso.setCargaHoraria(cargaHoraria);
        
        service.atualizarCurso(curso);
        System.out.println("Curso atualizado com sucesso!");
    }
    
    private static void excluirCurso() throws SQLException {
        System.out.print("\nDigite o ID do curso que deseja excluir: ");
        int id = scanner.nextInt();
        
        Curso curso = service.buscarCursoPorId(id);
        if (curso == null) {
            System.out.println("Curso não encontrado!");
            return;
        }
        
        service.excluirCurso(id);
        System.out.println("Curso excluído com sucesso!");
    }
    
    private static void listarCursos() throws SQLException {
        List<Curso> cursos = service.listarTodosCursos();
        if (cursos.isEmpty()) {
            System.out.println("Não há cursos cadastrados!");
            return;
        }
        
        System.out.println("\n=== LISTA DE CURSOS ===");
        for (Curso curso : cursos) {
            System.out.println(curso);
        }
    }
    
    // Métodos para operações com Alunos
    private static void cadastrarAluno() throws SQLException {
        System.out.println("\n=== CADASTRAR NOVO ALUNO ===");
        
        System.out.print("Nome do aluno: ");
        String nome = scanner.nextLine();
        
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        
        // Listar cursos disponíveis
        List<Curso> cursos = service.listarTodosCursos();
        if (cursos.isEmpty()) {
            System.out.println("Não há cursos cadastrados! Cadastre um curso primeiro.");
            return;
        }
        
        System.out.println("\nCursos disponíveis:");
        for (Curso curso : cursos) {
            System.out.println(curso);
        }
        
        System.out.print("\nDigite o ID do curso: ");
        int cursoId = scanner.nextInt();
        
        Curso curso = service.buscarCursoPorId(cursoId);
        if (curso == null) {
            System.out.println("Curso não encontrado!");
            return;
        }
        
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setEmail(email);
        aluno.setMatricula(matricula);
        aluno.setCurso(curso);
        
        service.cadastrarAluno(aluno);
        System.out.println("Aluno cadastrado com sucesso! ID: " + aluno.getId());
    }
    
    private static void buscarAluno() throws SQLException {
        System.out.print("\nDigite o ID do aluno: ");
        int id = scanner.nextInt();
        
        Aluno aluno = service.buscarAlunoPorId(id);
        if (aluno != null) {
            System.out.println(aluno.exibirDados());
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }
    
    private static void atualizarAluno() throws SQLException {
        System.out.print("\nDigite o ID do aluno que deseja atualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        Aluno aluno = service.buscarAlunoPorId(id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        
        System.out.print("Novo nome do aluno (atual: " + aluno.getNome() + "): ");
        String nome = scanner.nextLine();
        
        System.out.print("Novo CPF (atual: " + aluno.getCpf() + "): ");
        String cpf = scanner.nextLine();
        
        System.out.print("Novo email (atual: " + aluno.getEmail() + "): ");
        String email = scanner.nextLine();
        
        System.out.print("Nova matrícula (atual: " + aluno.getMatricula() + "): ");
        String matricula = scanner.nextLine();
        
        // Listar cursos disponíveis
        List<Curso> cursos = service.listarTodosCursos();
        System.out.println("\nCursos disponíveis:");
        for (Curso curso : cursos) {
            System.out.println(curso);
        }
        
        System.out.print("\nDigite o ID do novo curso (atual: " + aluno.getCurso().getId() + "): ");
        int cursoId = scanner.nextInt();
        
        Curso curso = service.buscarCursoPorId(cursoId);
        if (curso == null) {
            System.out.println("Curso não encontrado!");
            return;
        }
        
        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setEmail(email);
        aluno.setMatricula(matricula);
        aluno.setCurso(curso);
        
        service.atualizarAluno(aluno);
        System.out.println("Aluno atualizado com sucesso!");
    }
    
    private static void excluirAluno() throws SQLException {
        System.out.print("\nDigite o ID do aluno que deseja excluir: ");
        int id = scanner.nextInt();
        
        Aluno aluno = service.buscarAlunoPorId(id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        
        service.excluirAluno(id);
        System.out.println("Aluno excluído com sucesso!");
    }
    
    private static void listarAlunos() throws SQLException {
        List<Aluno> alunos = service.listarTodosAlunos();
        if (alunos.isEmpty()) {
            System.out.println("Não há alunos cadastrados!");
            return;
        }
        
        System.out.println("\n=== LISTA DE ALUNOS ===");
        for (Aluno aluno : alunos) {
            System.out.println(aluno.exibirDados());
        }
    }
} 