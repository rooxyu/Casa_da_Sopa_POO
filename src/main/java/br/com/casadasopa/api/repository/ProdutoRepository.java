/*
 * Módulo: CRUD de Produto
 * Responsável pelo módulo (estudo, apresentação e manutenção): Davi
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.repository;

import br.com.casadasopa.api.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
}
