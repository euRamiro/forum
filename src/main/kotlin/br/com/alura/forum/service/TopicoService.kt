package br.com.alura.forum.service

import br.com.alura.forum.dto.AtualizaTopicoForm
import br.com.alura.forum.dto.NovoTopicoForm
import br.com.alura.forum.dto.TopicoPorCategoriaDto
import br.com.alura.forum.dto.TopicoView
import br.com.alura.forum.exception.NotFoundException
import br.com.alura.forum.mapper.TopicoFormMapper
import br.com.alura.forum.mapper.TopicoViewMapper
import br.com.alura.forum.repository.TopicoRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.RequestBody

@Service
class TopicoService(
    private val topicoRepository: TopicoRepository,
    private val topicoViewMapper: TopicoViewMapper,
    private val topicoFormMapper: TopicoFormMapper,
    private val notFoundMessage: String = "Tópico não encontrado"
) {

    fun listar(
        nomeCurso: String?,
        paginacao: Pageable
    ): Page<TopicoView> {
        val topicos = if (nomeCurso == null) {
            topicoRepository.findAll(paginacao)
        } else {
            topicoRepository.findByCursoNome(nomeCurso, paginacao)
        }
        return topicos.map { t ->
            topicoViewMapper.map(t)
        }
    }

    fun buscarPorId(id: Long): TopicoView {
        val topico = topicoRepository.findById(id)
            .orElseThrow { NotFoundException(notFoundMessage) }

        return topicoViewMapper.map(topico)
    }

    fun cadastrar(@RequestBody novoTopico: NovoTopicoForm): TopicoView {
        val topico = topicoFormMapper.map(novoTopico)
        topicoRepository.save(topico)
        return topicoViewMapper.map(topico)
    }

    fun atualizar(atualizarTopico: AtualizaTopicoForm): TopicoView {
        val topico = topicoRepository.findById(atualizarTopico.id)
            .orElseThrow { NotFoundException(notFoundMessage) }
        topico.titulo = atualizarTopico.titulo
        topico.mensagem = atualizarTopico.mensagem
        return topicoViewMapper.map(topico)
    }

    fun excluir(id: Long) {
        topicoRepository.deleteById(id)
    }

    fun relatorioPorCategoria(): List<TopicoPorCategoriaDto> {
        return topicoRepository.relatorioPorCategoria()
    }

}