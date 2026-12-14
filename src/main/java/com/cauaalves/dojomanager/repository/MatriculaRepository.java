package com.cauaalves.dojomanager.repository;

import com.cauaalves.dojomanager.domain.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository  extends JpaRepository<Matricula, Long> {
}
