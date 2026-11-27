/*
 * Módulo: CRUD de Venda
 * Responsável pelo módulo (estudo, apresentação e manutenção): Agatha
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.repository;

import br.com.casadasopa.api.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Integer> {
}
