// *** ABSTRAÇÃO AQUI ***
// Nosso contrato. Tod0 processador DEVE saber
// como 'iniciaarPagamento' e 'verificarStatus'
public interface ProcessadorPagamento {
    // Inicia o processo de pagamento e retorna um id da transação.
    String iniciarPagamento (Pedido pedido);

    // Verifica o status de uma transação existente.
    StatusPagamento verificarStatus(String idTransacao);
}
