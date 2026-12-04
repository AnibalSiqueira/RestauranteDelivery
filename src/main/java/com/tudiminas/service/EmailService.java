package com.tudiminas.service;

/**
 * Serviço de envio de e-mail.
 *
 * Para este projeto escolar o envio real não é configurado: o link de
 * recuperação é impresso no console do servidor e mantido no banco de dados
 * (tb_password_reset_tokens). Em produção, substitua este método por um envio
 * real com Jakarta Mail / JavaMail.
 */
public class EmailService {

    public static void enviarRecuperacaoSenha(String destino, String linkRedefinicao) {
        System.out.println("==============================================");
        System.out.println("[EMAIL SIMULADO] Para: " + destino);
        System.out.println("[EMAIL SIMULADO] Link de redefinição de senha: " + linkRedefinicao);
        System.out.println("==============================================");
    }
}
