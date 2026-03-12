package com.biopark.alunos.repository;

import com.biopark.alunos.model.Aluno;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AlunoRepository {

    private Map<Long, Aluno> alunos = new LinkedHashMap<>();
    private Long nextId = 1L;

    public AlunoRepository() {

        save(new Aluno("João Silva", "joao@email.com", "Engenharia de Software", "2024001"));
        save(new Aluno("Maria Souza", "maria@email.com", "Ciência da Computação", "2024002"));
        save(new Aluno("Pedro Lima", "pedro@email.com", "Sistemas de Informação", "2024003"));
    }

    public List<Aluno> findAll() {
        return new ArrayList<>(alunos.values());
    }

    public Optional<Aluno> findById(Long id) {
        return Optional.ofNullable(alunos.get(id));
    }

    public Aluno save(Aluno aluno) {

        if (aluno.getId() == null) {
            aluno.setId(nextId++);
        }

        alunos.put(aluno.getId(), aluno);
        return aluno;
    }

    public void deleteById(Long id) {
        alunos.remove(id);
    }
}