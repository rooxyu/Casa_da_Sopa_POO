/*
 * Módulo: CRUD de Endereço
 * Responsável pelo módulo (estudo, apresentação e manutenção): Anna Clara
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.repository;

import br.com.casadasopa.api.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Integer> {
}
