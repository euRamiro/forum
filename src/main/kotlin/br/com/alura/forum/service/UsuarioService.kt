package br.com.alura.forum.service

import br.com.alura.forum.model.Usuario
import br.com.alura.forum.repository.UsuarioRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class UsuarioService(
    private val repository: UsuarioRepository
) : UserDetailsService {

    fun buscarPorId(id: Long): Usuario {
        return repository.findById(id).get()
    }

    override fun loadUserByUsername(username: String?): UserDetails {
        val usuario = username?.let { repository.findByEmail(it) }
            ?: throw UsernameNotFoundException("Usuário não encontrado: $username")

        return UserDetail(usuario)
    }
}
