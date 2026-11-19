# Escopo — SeniorMove (Checkpoint 2, ADS1252)

## Problema e público
Idosos que fazem acompanhamento físico frequentemente esquecem horários de exercícios
recomendados, e cuidadores/familiares não têm um jeito simples de acompanhar se os
exercícios foram realizados. O SeniorMove organiza o cadastro de idosos, seus exercícios
recomendados (considerando restrições de saúde) e dispara lembretes de exercício.

**Público:** cuidadores (familiares ou profissionais) e administradores de uma equipe/clínica
que acompanha idosos.

## Proposta de valor (frase única)
"O SeniorMove ajuda cuidadores a lembrar idosos de fazerem os exercícios certos, na hora
certa, respeitando as restrições de saúde de cada um."

## Escopo desta primeira versão (dentro)
- Cadastro completo (CRUD) de **Idosos**: nome, idade, telefone, status ativo/inativo
- Cadastro completo (CRUD) de **Exercícios**: nome, descrição, duração, categoria
- Disparo de notificações reais do Android para lembrar de um exercício
- Histórico de notificações enviadas (confirmadas/pendentes)
- Dois perfis de acesso: **Administrador** (acesso total, inclusive gerenciar exercícios)
  e **Cuidador** (gerencia idosos e dispara notificações, mas não edita o catálogo de
  exercícios)
- Botão **Confirmar** dentro da própria notificação e painel de resumo (pendentes, confirmadas e adesão)
- **Saúde:** doenças e restrições por idoso, com bloqueio de exercícios incompatíveis ao disparar lembretes
- **Contato rápido:** ligar ou enviar SMS para o idoso direto do app
- **Login** com usuário e senha, offline, com **Criar conta** (novos Cuidadores, com pergunta de segurança), **Esqueci a senha** (pela pergunta de segurança) e atalhos de demonstração
- **Perfis com permissões diferentes** (Administrador gerencia usuários, exercícios e exclusões; Cuidador cuida dos idosos) e **tela de Usuários** só para o Administrador
- **Foto do idoso** tirada pela câmera do celular
- **Endereço pelo CEP** (API externa ViaCEP) no cadastro do idoso
- **Nuvem:** cópia dos idosos e exercícios no Firebase Firestore (opcional, exige o `google-services.json`)
- **Regra de idade:** o cadastro só aceita idosos de 60 a 130 anos
- **Testes unitários (JUnit)** das regras de compatibilidade de exercícios e de idade
- Persistência local (SQLite via Room) para todos os cadastros

## Fora desta primeira versão 
- Doenças e Restrições em tabelas próprias com associação N:N (hoje são um catálogo fixo no código)
- Sincronização remota nos dois sentidos (hoje o Firestore só recebe uma cópia de ida) e regras de segurança do Firestore
- Geração automática/agendada de notificações por horário de disponibilidade

## Cobertura dos requisitos mínimos
6 telas; Login, Criar conta, Recuperar senha, Menu, Lista e Formulário de Idoso, Lista e Formulário de Exercício, Saúde (lista e formulário), Notificações e Contato rápido e Usuários (13 telas) 
2 perfis de acesso Administrador e Cuidador, com login por usuário e senha (`LoginActivity`, `UsuarioRepository`) e permissões diferentes (`Sessao`, tela `UsuariosActivity`, exclusões e exercícios só para o Administrador)
CRUD em 2 entidades ; Idoso e Exercício, via Room (`IdosoRepository`, `ExercicioRepository`) 
1 API externa; ViaCEP via Retrofit (`network/`), usada para buscar o endereço pelo CEP no cadastro do idoso
1 recurso nativo  Notificações do Android (`NotificationHelper`) e câmera (foto do idoso)
Persistência local + remota ; Local: Room (`AppDatabase`). Remota: Firebase Firestore (`FirestoreSyncService`), cópia de ida, ativa com o `google-services.json`
