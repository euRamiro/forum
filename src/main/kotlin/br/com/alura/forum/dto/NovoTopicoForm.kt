package br.com.alura.forum.dto

import jakarta.annotation.Nonnull
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Size

data class NovoTopicoForm (
    @field:NotEmpty
    @field:Size(min = 3, max = 100)
    val titulo: String,
    @field:NotEmpty
    @field:Size(min = 5, max = 1000)
    val mensagem: String,
    @field:Nonnull
    val idCurso: Long,
    @field:Nonnull
    val idAutor: Long
)
