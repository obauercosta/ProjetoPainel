package com.escola.service;

import com.escola.dao.AlunoDAO;
import com.escola.dao.CursoDAO;
import com.escola.model.Aluno;
import com.escola.model.Curso;
import java.sql.SQLException;
import java.util.List;

/**
 * Classe de serviço que gerencia as operações de negócio
 */
public class CadastroService {
    private AlunoDAO alunoDAO;
    private CursoDAO cursoDAO;
    
    public CadastroService() {
        this.alunoDAO = new AlunoDAO();
        this.cursoDAO = new CursoDAO();
    }
    
    // Operações de Curso
    public void cadastrarCurso(Curso curso) throws SQLException {
        cursoDAO.inserir(curso);
    }
    
    public Curso buscarCursoPorId(int id) throws SQLException {
        return cursoDAO.buscarPorId(id);
    }
    
    public void atualizarCurso(Curso curso) throws SQLException {
        cursoDAO.atualizar(curso);
    }
    
    public void excluirCurso(int id) throws SQLException {
        cursoDAO.excluir(id);
    }
    
    public List<Curso> listarTodosCursos() throws SQLException {
        return cursoDAO.listarTodos();
    }
    
    // Operações de Aluno
    public void cadastrarAluno(Aluno aluno) throws SQLException {
        alunoDAO.inserir(aluno);
    }
    
    public Aluno buscarAlunoPorId(int id) throws SQLException {
        return alunoDAO.buscarPorId(id);
    }
    
    public void atualizarAluno(Aluno aluno) throws SQLException {
        alunoDAO.atualizar(aluno);
    }
    
    public void excluirAluno(int id) throws SQLException {
        alunoDAO.excluir(id);
    }
    
    public List<Aluno> listarTodosAlunos() throws SQLException {
        return alunoDAO.listarTodos();
    }
} 