# Escopo — SeniorMove (Checkpoint 1, ADS1252)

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
- Persistência local (SQLite via Room) para todos os cadastros

## Fora desta primeira versão 
- Doenças e Restrições em tabelas próprias com associação N:N (hoje são um catálogo fixo no código)
- Autenticação real com senha (login hoje só escolhe o perfil)
- Sincronização remota automática (Firebase) — arquitetura pronta
- Geração automática/agendada de notificações por horário de disponibilidade

## Cobertura dos requisitos mínimos
6 telas; Login, Menu, Lista e Formulário de Idoso, Lista e Formulário de Exercício, Saúde (lista e formulário), Notificações e Contato rápido (10 telas) 
2 perfis de acesso Administrador e Cuidador (`LoginActivity` + regra em `ExercicioListActivity`) 
CRUD em 2 entidades ; Idoso e Exercício, via Room (`IdosoRepository`, `ExercicioRepository`) 
1 API externa;  Estrutura Retrofit pronta (`network/`); 
1 recurso nativo  Notificações push do Android (`NotificationHelper`)
Persistência local + remota ; Local: Room (pronto). Remota: contrato pronto em `RemoteSyncService`
