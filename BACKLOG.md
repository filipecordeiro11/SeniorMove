# Backlog — SeniorMove (T01, ADS1252)

> Atualizado em 08/11/2026.

## Concluído
- [x] 13 telas: Login, Criar conta, Recuperar senha, Menu, Lista/Formulário de Idoso, Lista/Formulário de Exercício, Saúde (lista e formulário), Notificações, Contato rápido, Usuários
- [x] Saúde: doenças e restrições por idoso e bloqueio de exercícios incompatíveis (catálogo fixo) (ARTHUR E MARCOS)
- [x] Contato rápido: ligar e enviar SMS pelo app (ARTHUR E MARCOS)
- [x] CRUD de Idoso e de Exercício (FILIPE E KENNETH)
- [x] Login com usuário e senha (hash SHA-256) e 2 perfis (RESPONSÁVEL: ___)
- [x] Criar conta: cadastro de novos Cuidadores pela tela de login (RESPONSÁVEL: ___)
- [x] Esqueci a senha offline, pela pergunta de segurança (RESPONSÁVEL: ___)
- [x] Permissões por perfil, tela de Usuários e atalhos de demonstração no login (RESPONSÁVEL: ___)
- [x] API externa ViaCEP: endereço pelo CEP no cadastro do idoso (RESPONSÁVEL: ___)
- [x] Câmera: foto do idoso no cadastro, nas listas e na notificação (RESPONSÁVEL: ___)
- [x] Persistência remota: envio dos dados para o Firebase Firestore (RESPONSÁVEL: ___)
- [x] 2 perfis (Cuidador/Administrador) com regra de permissão no catálogo de exercícios (TODOS OS INTEGRANTES)
- [x] Visual novo: tema azul escuro com modo claro e escuro legíveis, menu com cards, barra superior, botão flutuante (+), estado vazio e Snackbar (TODOS OS INTEGRANTES)
- [x] Botão Confirmar dentro da notificação e painel de resumo (pendentes, confirmadas, adesão) (TODOS OS INTEGRANTES)
- [x] Recurso nativo: notificação do Android (com pedido de permissão no Android 13+) (TODOS OS INTEGRANTES)
- [x] Histórico de notificações com confirmação por toque (pendente → confirmada) (MARCOS E ARTHUR)
- [x] Escopo, documentação (`docs/DOCUMENTACAO.md`): requisitos, modelagem, arquitetura e pilha (FILIPE E KENNETH)


## COISAS QUE AINDA QUEREMOS FAZER ATÉ A T02 (A PARTE FINAL) 

Sincronização remota nos dois sentidos (baixar dados do Firestore) e regras de segurança

Doenças e Restrições em tabelas próprias com CRUD (hoje é um catálogo fixo no código)
Agendar notificações automáticas por disponibilidade do idoso (WorkManager)
Identidade visual (ícone do app e fontes)
Testes automatizados básicos 
Idosos: telas de listagem/formulário de Idoso, validações
Exercícios e perfis: telas de Exercício, regra de acesso Admin x Cuidador
Notificações e API externa: notificação nativa, confirmação, painel de resumo e (T02) API externa
Infra e documentação: Gradle/Firebase, README, documentação, backlog, apresentação
