/*
 * Módulo: CRUD de Cliente
 * Responsável pelo módulo (estudo, apresentação e manutenção): Ana Vitória
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.repository;

import br.com.casadasopa.api.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
