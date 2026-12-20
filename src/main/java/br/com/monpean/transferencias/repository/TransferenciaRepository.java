package br.com.monpean.transferencias.repository;

import br.com.monpean.transferencias.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferenciaRepository extends JpaRepository<Transferencia, Long> {

}
