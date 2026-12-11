
Modelagem Básica (O Core do Sistema)
• Produto: Contém SKU (código único), nome, descrição, preço de custo, preço de venda, quantidade atual e estoque mínimo.
• Categoria e Fornecedor: Permitem organizar o catálogo e vincular quem fornece cada item (relacionamentos @ManyToOne e @ManyToMany).
• Movimentação de Estoque: É o coração do sistema. Em vez de alterar a quantidade do produto diretamente via PUT, você registra uma movimentação com tipo (ENTRADA, SAIDA, AJUSTE, DEVOLUCAO), quantidade, data/hora, motivo e o usuário responsável.

2. Regras de Negócio Essenciais

• Bloqueio de Estoque Negativo: Impeça qualquer movimentação de saída se a quantidade solicitada for maior que o saldo disponível.
• Atualização Transacional: Use @Transactional para garantir que a criação do registro de movimentação e a atualização do saldo do produto ocorram juntas. Se uma falhar, a outra é desfeita.
• Alerta de Estoque Mínimo: Crie um endpoint ou flag que liste todos os produtos cujo saldo atual ficou abaixo do limite mínimo configurado.
• Inativação em vez de Exclusão (Soft Delete): Produtos que já tiveram movimentações não podem ser apagados do banco para não quebrar o histórico. Eles devem ser apenas marcados como ativo = false.

3. Funcionalidades Extras planejadas

• Controle de Lotes e Validade (PEPS/FIFO): Em vez de somar tudo em um único número, controle o estoque por lotes com data de validade. Na saída, o sistema dá baixa automaticamente nos lotes que vencem primeiro.
• Reserva de Estoque: Simule um cenário de venda onde o produto fica "reservado" aguardando confirmação de pagamento. O saldo físico continua igual, mas o saldo disponível para novos pedidos diminui.
• Controle de Concorrência (Optimistic Locking): Use a anotação @Version do JPA na entidade Produto. Isso evita que dois usuários deem baixa no último item do estoque ao mesmo tempo e gerem inconsistência.
• Relatórios e Exportação: Crie endpoints com filtros avançados (usando Spring Data JPA Specifications) para consultar movimentações por período e exportar um resumo em CSV ou PDF.
• Auditoria Automática: Use @CreatedDate, @LastModifiedDate e @CreatedBy (Spring Data Auditing) para registrar automaticamente quem criou ou alterou cada registro.
• Perfis de Acesso (Spring Security + JWT): Separe as permissões entre Operador (pode apenas registrar entradas e saídas) e Gerente (pode cadastrar produtos, fazer ajustes manuais de inventário e ver relatórios financeiros).

4. Stack Técnica Recomendada

• Banco de Dados e Migrations: PostgreSQL com Flyway para versionar a criação das tabelas.
• Documentação: SpringDoc OpenAPI (Swagger) para testar todos os endpoints de movimentação visualmente.
• Testes: JUnit 5 + Mockito para testar as regras de bloqueio de saldo e Testcontainers para testar as transações reais no banco.

5. Arquitetura 
Domain - regra de negócio 
Application - caso de uso 
Adapter - Entrada e Saída