package com.example.produto.dto;

import com.example.produto.enums.StatusConfirmacao;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConfirmacaoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long pedidoId;
    private StatusConfirmacao status;
}
