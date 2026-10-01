# SeniorMove — Documentação do Projeto (T01 · ADS1252)

> Projeto Integrador do Módulo — 1ª Etapa. App Android (Java) para lembrar idosos de fazerem
> os exercícios certos, na hora certa, respeitando suas restrições de saúde.

## 1. Domínio e problema
Idosos que fazem acompanhamento físico frequentemente esquecem os horários dos exercícios
recomendados, e cuidadores/familiares não têm um jeito simples de saber se foram realizados.
O domínio é **saúde e bem-estar do idoso (acompanhamento de atividade física)**.

**Proposta de valor:** "O SeniorMove ajuda cuidadores a lembrar idosos de fazerem os exercícios
certos, na hora certa, respeitando as restrições de saúde de cada um."

## 2. Público-alvo
| Perfil | Descrição | O que faz no app |
|---|---|---|
| **Cuidador** | Familiar ou profissional que acompanha idosos | Cadastra/edita idosos, consulta exercícios, dispara e confirma notificações |
| **Administrador** | Responsável pela equipe/clínica | Tudo do Cuidador + gerencia o catálogo de exercícios |
| Idoso (usuário final indireto) | Pessoa acompanhada | Recebe o lembrete de exercício |

## 3. Requisitos funcionais
| ID | Requisito | Perfil | Status |
|---|---|---|---|
| RF01 | Escolher o perfil de acesso ao entrar (Cuidador ou Administrador) | Todos | Implementado (sem senha) |
| RF02 | Cadastrar, listar, editar e excluir idosos (nome, idade, telefone, ativo/inativo) | Ambos | Implementado |
| RF03 | Cadastrar, listar, editar e excluir exercícios (nome, descrição, duração, categoria) | Administrador | Implementado |
| RF04 | Cuidador pode apenas visualizar o catálogo de exercícios | Cuidador | Implementado |
| RF05 | Disparar notificação real do Android lembrando um idoso ativo de um exercício | Ambos | Implementado (disparo manual) |
| RF06 | Registrar cada notificação no histórico com status pendente/confirmada | Ambos | Implementado |
| RF07 | Confirmar que o exercício foi realizado (toque na notificação do histórico) | Ambos | Implementado |
| RF08 | Exibir painel de resumo na tela de Notificações (pendentes, confirmadas e adesão) | Ambos | Implementado |
| RF09 | Guardar os dados localmente no aparelho | Ambos | Implementado (Room) |
| RF10 | Sincronizar os dados com um serviço remoto | Ambos | Planejado (T02) |
| RF11 | Cadastrar doenças e restrições de cada idoso e impedir exercícios incompatíveis | Ambos | Implementado (catálogo fixo; tabelas próprias no T02) |
| RF12 | Agendar notificações automáticas pela disponibilidade do idoso | Ambos | Planejado (WorkManager) |
| RF13 | Autenticação com usuário e senha | Todos | Planejado (T02) |
| RF14 | Confirmar o exercício pelo botão "Confirmar" da própria notificação | Ambos | Implementado |
| RF15 | Consumir uma API externa pertinente ao domínio | Ambos | Planejado (T02); estrutura Retrofit já pronta |
| RF16 | Contato rápido: ligar ou enviar SMS para o idoso a partir do app (abre o discador e o app de mensagens) | Ambos | Implementado |

## 4. Requisitos não funcionais
| ID | Categoria | Requisito |
|---|---|---|
| RNF01 | Usabilidade | Telas simples, textos legíveis e botões grandes, pensando em usuários de pouca familiaridade com tecnologia |
| RNF02 | Compatibilidade | Rodar em Android 7.0 (API 24) ou superior |
| RNF03 | Disponibilidade | Funcionar offline para cadastros (persistência local); só a sincronização remota e a API externa (T02) exigirão internet |
| RNF04 | Manutenibilidade | Código em camadas (UI, repositório, dados, rede), sem regra de acesso a dados dentro das Activities |
| RNF05 | Privacidade | Dados de saúde são sensíveis (LGPD): ficam no aparelho e a sincronização remota deve exigir autenticação |
| RNF06 | Desempenho | Telas de lista abrem sem travar; consultas ao banco devem sair da main thread (pendente, ver limitações) |
| RNF07 | Segurança de rede | Tráfego apenas por HTTPS (`usesCleartextTraffic=false`) |
| RNF08 | Rastreabilidade | Todo o código versionado em Git, com commits de todos os integrantes |
| RNF09 | Acessibilidade visual | Interface legível nos modos claro e escuro, com paleta azul, branco e preto e contraste adequado |

## 5. Regras de negócio (herdadas do projeto original em Java/IntelliJ)
- RN01 — Só idosos **ativos** recebem notificação.
- RN02 — A notificação registra idoso, exercício, data/hora e status (pendente até ser confirmada).
- RN03 — Apenas o **Administrador** cria, edita ou exclui exercícios.
- RN04 — Um exercício não é indicado a idoso com restrição incompatível. As restrições do idoso são as marcadas diretamente mais as trazidas por suas doenças (RF11).

## 6. Modelagem de dados
Entidades já persistidas com Room (SQLite): **Idoso**, **Exercicio**, **Notificacao**.
`Doenca`, `Restricao` e `Disponibilidade` existem como classes de domínio (herdadas do projeto original) e
viram tabelas no T02. Por ora, RF11 usa um catálogo fixo (`CatalogoSaude`) e RF12 ainda não foi implementado.

```mermaid
erDiagram
    IDOSO ||--o{ NOTIFICACAO : recebe
    EXERCICIO ||--o{ NOTIFICACAO : "é lembrado em"
    IDOSO {
        int id PK
        string nome
        int idade
        string telefone
        boolean ativo
        string doencas "nomes do catálogo, separados por vírgula"
        string restricoes "nomes do catálogo, separados por vírgula"
    }
    EXERCICIO {
        int id PK
        string nome
        string descricao
        int duracaoMinutos
        string categoria
        string restricoesIncompativeis "nomes do catálogo, separados por vírgula"
    }
    NOTIFICACAO {
        int id PK
        int idosoId FK
        string idosoNome
        int exercicioId FK
        string exercicioNome
        string dataHora
        boolean confirmada
    }
```

**Decisões de modelagem:**
- `doencas`, `restricoes` e `restricoesIncompativeis` guardam nomes de um catálogo fixo (`CatalogoSaude`), separados por vírgula, o que evita mudar o banco na v1; a versão normalizada (Doença N:N Restrição, Idoso N:N Doença) é o próximo passo do modelo.
- O vínculo doença → restrição do catálogo é ilustrativo (projeto acadêmico); em uso real deve vir de um profissional de saúde.
- `Notificacao` guarda `idosoNome` e `exercicioNome` de propósito (desnormalização): o histórico continua legível
  mesmo se o idoso ou o exercício forem editados/excluídos depois.

## 7. Arquitetura
Arquitetura em **camadas**, com dependência sempre no sentido UI → Repository → Data/Network.

```mermaid
flowchart TD
    UI["ui/ — Activities e Adapters<br/>Login, Menu, Idosos, Exercícios, Notificações"] --> REPO["repository/ — IdosoRepository,<br/>ExercicioRepository, NotificacaoRepository"]
    UI -.planejado.-> NET["network/ — Retrofit + Gson<br/>(estrutura pronta)"]
    UI --> SRV["service/ — NotificationHelper"]
    REPO --> LOCAL["data/local/ — Room<br/>AppDatabase + DAOs"]
    REPO -.planejado.-> REMOTE["data/remote/ — RemoteSyncService<br/>(Firebase Firestore)"]
    LOCAL --> DB[("SQLite<br/>seniormove.db")]
    NET --> API(("API externa<br/>(a definir no T02)"))
    MODEL["model/ — Idoso, Exercicio,<br/>Notificacao + Doenca, Restricao,<br/>Disponibilidade"] -.usado por todas.-> REPO
```

| Camada | Pacote | Responsabilidade |
|---|---|---|
| Interface | `ui/` | Telas (Activities + XML) e adapters das listas. Não acessa o banco diretamente |
| Repositório | `repository/` | Única porta de entrada para os dados; une local e, no futuro, remoto |
| Dados locais | `data/local/` | Room: `AppDatabase` e DAOs com o CRUD |
| Dados remotos | `data/remote/` | Contrato da sincronização remota (implementação no T02) |
| Rede | `network/` | Estrutura Retrofit pronta; ainda não usada pelas telas (API externa prevista no T02) |
| Serviço nativo | `service/` | Canal e envio de notificações do Android |
| Modelo | `model/` | Entidades e regras do domínio |

### Navegação entre telas (10 telas)
```mermaid
flowchart LR
    L[Login] --> M[Menu]
    M --> IL[Lista de Idosos] --> IF[Formulário de Idoso]
    M --> EL[Lista de Exercícios] --> EF["Formulário de Exercício<br/>(só Administrador)"]
    M --> N["Notificações<br/>+ Resumo"]
    M --> SL[Saúde: lista de idosos] --> SF["Formulário de Saúde<br/>(doenças e restrições)"]
    M --> C["Contato rápido<br/>(discador e SMS)"]
    M -->|Sair| L
```

## 8. Justificativa da pilha tecnológica
| Escolha | Por quê | Alternativa considerada |
|---|---|---|
| **Android nativo em Java** | É o requisito da disciplina; Java é a linguagem que o time já usa no curso e no projeto original | Kotlin/Flutter: exigiriam reaprender a base e reescrever o projeto |
| **Room (SQLite)** | Persistência local oficial do Android, com CRUD via anotações e verificação de SQL em tempo de compilação. Substitui o MySQL/JDBC do projeto original, que não pode ser acessado de um celular | SQLite puro: mais código repetitivo e mais propenso a erro |
| **Retrofit + Gson** | Padrão de mercado para consumir APIs REST; conteúdo do próximo bloco da disciplina (SOA/Retrofit) | `HttpURLConnection`: parsing manual de JSON |
| **Material Components + tema DayNight** | Paleta azul escuro, branco e preto com cores separadas em `values` e `values-night`, para o texto continuar legível nos modos claro e escuro | Cores fixas nos layouts (deixavam texto ilegível no modo escuro) |
| **API externa (a definir)** | Será escolhida uma API pertinente ao domínio no bloco de APIs REST (T02) | Manter a "dica do dia" (Advice Slip), removida por não ser pertinente ao domínio |
| **NotificationCompat** | Recurso nativo pedido no escopo; compatível com versões antigas do Android | — |
| **Firebase Firestore (planejado)** | Persistência remota sem servidor próprio, com plano gratuito e SDK Android oficial | API REST própria: exigiria hospedar e manter um back-end |
| **Arquitetura em camadas + Repository** | Cumpre o requisito de separar interface, regra e dados, e permite trocar/adicionar a fonte remota sem mexer nas telas | Tudo dentro da Activity: rápido, mas difícil de testar e manter |

## 9. Cobertura dos requisitos mínimos do Projeto Integrador
| Requisito do guia | Situação atual |
|---|---|
| 6 telas funcionais | ✅ 10 telas |
| 2 perfis de acesso | 🟡 Perfis Cuidador/Administrador com regra de permissão; falta login com senha (RF13) |
| CRUD em 2 entidades | ✅ Idoso e Exercício |
| Persistência local + remota | 🟡 Local pronta (Room); remota planejada para o T02 (RF10) |
| 1 API externa | 🟡 Estrutura Retrofit pronta; API pertinente ao domínio será integrada no T02 |
| 1 recurso nativo | ✅ Notificações do Android |
| Código em camadas | ✅ ui / repository / data / network / service / model |
| Git com histórico distribuído, README e backlog | 🟡 README e backlog prontos; commits de todos os integrantes dependem do time |

## 10. Limitações conhecidas (assumidas nesta etapa)
- `allowMainThreadQueries()` ligado no Room: simplificação do protótipo; migrar para threads/ViewModel no T02.
- Login só escolhe o perfil, sem senha.
- O disparo de notificação é manual (usa o primeiro idoso ativo e o primeiro exercício).
- Nenhuma API externa em uso nas telas por enquanto (requisito mínimo a cumprir no T02).
- Sem testes automatizados.

## 11. Próximos passos (T02 — 19/11)
1. Persistência remota (Firebase Firestore) via `RemoteSyncService`.
2. Autenticação real (usuário/senha) com dois perfis.
3. Doenças e Restrições em tabelas próprias (hoje catálogo fixo guardado como texto), com CRUD.
4. Agendamento automático de lembretes (WorkManager).
5. Integrar uma API externa pertinente ao domínio com Retrofit.
6. Consultas fora da main thread; testes básicos.
