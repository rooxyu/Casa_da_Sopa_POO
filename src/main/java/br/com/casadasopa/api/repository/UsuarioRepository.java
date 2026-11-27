/*
 * Módulo: CRUD de Usuário
 * Responsável pelo módulo (estudo, apresentação e manutenção): João Pedro
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.repository;

import br.com.casadasopa.api.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
