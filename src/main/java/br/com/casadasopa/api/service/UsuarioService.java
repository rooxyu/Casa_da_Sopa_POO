/*
 * Módulo: CRUD de Usuário
 * Responsável pelo módulo (estudo, apresentação e manutenção): João Pedro
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.service;

import br.com.casadasopa.api.dto.UsuarioDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

@Service
@Transactional
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<Usuario> listar() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Usuario buscaPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    public Usuario criar(UsuarioDto dto) {
        Usuario entidade = new Usuario();
        preencher(entidade, dto);
        // flush faz erros de unicidade serem devolvidos nesta requisição.
        return repository.saveAndFlush(entidade);
    }

    public Usuario atualizar(Integer id, UsuarioDto dto) {
        Usuario entidade = buscaPorId(id);
        preencher(entidade, dto);
        entidade.setIdUsuario(id);
        return repository.saveAndFlush(entidade);
    }

    public void remover(Integer id) {
        repository.delete(buscaPorId(id));
        repository.flush();
    }

    private void preencher(Usuario entidade, UsuarioDto dto) {
        if (dto.getComissao() != null && !"vendedora".equals(dto.getCargo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comissão permitida somente para vendedora.");
        }
        if (dto.getSenha().getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Senha deve ter no máximo 72 bytes UTF-8.");
        }
        entidade.setNome(dto.getNome());
        entidade.setEmail(dto.getEmail().trim().toLowerCase(java.util.Locale.ROOT));
        entidade.setTelefone(dto.getTelefone());
        entidade.setSenha(passwordEncoder.encode(dto.getSenha()));
        entidade.setCargo(dto.getCargo());
        entidade.setComissao(dto.getComissao());
        entidade.setIsAtivo(dto.getIsAtivo());
    }
}
