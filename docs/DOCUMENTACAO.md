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
| RF01 | Entrar com usuário e senha; o perfil (Cuidador ou Administrador) vem do usuário | Todos | Implementado |
| RF02 | Cadastrar, listar, editar e excluir idosos (nome, idade de 60 a 130 anos, telefone, ativo/inativo) | Ambos | Implementado |
| RF03 | Cadastrar, listar, editar e excluir exercícios (nome, descrição, duração, categoria) | Administrador | Implementado |
| RF04 | Cuidador pode apenas visualizar o catálogo de exercícios | Cuidador | Implementado |
| RF05 | Disparar notificação real do Android lembrando um idoso ativo de um exercício | Ambos | Implementado (disparo manual) |
| RF06 | Registrar cada notificação no histórico com status pendente/confirmada | Ambos | Implementado |
| RF07 | Confirmar que o exercício foi realizado (toque na notificação do histórico) | Ambos | Implementado |
| RF08 | Exibir painel de resumo na tela de Notificações (pendentes, confirmadas e adesão) | Ambos | Implementado |
| RF09 | Guardar os dados localmente no aparelho | Ambos | Implementado (Room) |
| RF10 | Sincronizar os dados com um serviço remoto | Ambos | Implementado (cópia de ida para o Firestore; exige o `google-services.json`) |
| RF11 | Cadastrar doenças e restrições de cada idoso e impedir exercícios incompatíveis | Ambos | Implementado (catálogo fixo; tabelas próprias no T02) |
| RF12 | Agendar notificações automáticas pela disponibilidade do idoso | Ambos | Planejado (WorkManager) |
| RF13 | Autenticação com usuário e senha, sem depender de internet; cada pessoa pode criar a própria conta (sempre como Cuidador, com pergunta de segurança) | Todos | Implementado (senha com hash SHA-256 no banco local) |
| RF14 | Confirmar o exercício pelo botão "Confirmar" da própria notificação | Ambos | Implementado |
| RF15 | Consultar o endereço pelo CEP (API externa ViaCEP) no cadastro do idoso | Ambos | Implementado |
| RF17 | Tirar a foto do idoso pela câmera do celular e mostrá-la nas listas e na notificação | Ambos | Implementado |
| RF18 | Permissões diferentes por perfil: só o Administrador edita exercícios, exclui registros, abre a tela de Usuários e envia dados para a nuvem | Ambos | Implementado |
| RF19 | Tela de Usuários (Administrador): listar contas, mudar o perfil e redefinir senhas; o sistema não fica sem Administrador | Administrador | Implementado |
| RF20 | Recuperar a senha sem internet, respondendo a pergunta de segurança cadastrada na criação da conta | Todos | Implementado |
| RF21 | Mostrar quem está logado e o que o perfil pode fazer (Menu e mensagem ao entrar); atalhos de demonstração no login | Todos | Implementado |
| RF22 | Validar a idade no cadastro: só idosos (de 60 a 130 anos), com mensagem de erro para idade abaixo de 60 ou acima de 130 (RN05) | Ambos | Implementado |
| RF16 | Contato rápido: ligar ou enviar SMS para o idoso a partir do app (abre o discador e o app de mensagens) | Ambos | Implementado |

## 4. Requisitos não funcionais
| ID | Categoria | Requisito |
|---|---|---|
| RNF01 | Usabilidade | Telas simples, textos legíveis e botões grandes, pensando em usuários de pouca familiaridade com tecnologia |
| RNF02 | Compatibilidade | Rodar em Android 7.0 (API 24) ou superior |
| RNF03 | Disponibilidade | Funcionar offline (login, recuperação de senha, cadastros, restrições e notificações); só a busca de CEP e o envio para a nuvem exigem internet |
| RNF04 | Manutenibilidade | Código em camadas (UI, repositório, dados, rede), sem regra de acesso a dados dentro das Activities |
| RNF05 | Privacidade | Dados de saúde são sensíveis (LGPD): ficam no aparelho e a sincronização remota deve exigir autenticação |
| RNF06 | Desempenho | Telas de lista abrem sem travar; consultas ao banco devem sair da main thread (pendente, ver limitações) |
| RNF07 | Segurança de rede | Tráfego apenas por HTTPS (`usesCleartextTraffic=false`) |
| RNF08 | Rastreabilidade | Todo o código versionado em Git, com commits de todos os integrantes |
| RNF09 | Acessibilidade visual | Interface legível nos modos claro e escuro, com paleta azul, branco e preto e contraste adequado |

## 5. Regras de negócio
- RN01 — Só idosos **ativos** recebem notificação.
- RN02 — A notificação registra idoso, exercício, data/hora e status (pendente até ser confirmada).
- RN03 — Apenas o **Administrador** cria, edita ou exclui exercícios.
- RN04 — Um exercício não é indicado a idoso com restrição incompatível. As restrições do idoso são as marcadas diretamente mais as trazidas por suas doenças (RF11).
- RN05 — O cadastro só aceita idosos de **60 a 130 anos** (classe `IdadeValidador`; 60 é a idade a partir da qual o Estatuto da Pessoa Idosa considera alguém idoso). Abaixo de 60, o app pede uma idade de idoso; acima de 130, avisa que a idade é inválida.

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
        string fotoPath "caminho da foto no aparelho"
        string cep
        string logradouro
        string bairro
        string cidade
    }
    USUARIO {
        int id PK
        string login
        string senhaHash "SHA-256"
        string perfil "CUIDADOR ou ADMINISTRADOR"
        string perguntaSeguranca
        string respostaHash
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

**Banco:** na versão 2, o Idoso ganhou `fotoPath`, `cep`, `logradouro`, `bairro` e `cidade`, e foi criada a tabela `usuario` (login, senhaHash, perfil); na versão 3, o `usuario` ganhou `perguntaSeguranca` e `respostaHash`. As migrações `MIGRACAO_1_2` e `MIGRACAO_2_3` mantêm os dados antigos.

## 7. Arquitetura
Arquitetura em **camadas**, com dependência sempre no sentido UI → Repository → Data/Network.

```mermaid
flowchart TD
    UI["ui/ — Activities e Adapters<br/>Login, Criar conta, Menu, Idosos, Exercícios, Saúde, Notificações, Contato"] --> REPO["repository/ — IdosoRepository,<br/>ExercicioRepository, NotificacaoRepository"]
    UI --> NET["network/ — Retrofit + Gson<br/>ViaCepService"]
    UI --> SRV["service/ — NotificationHelper"]
    REPO --> LOCAL["data/local/ — Room<br/>AppDatabase + DAOs"]
    REPO --> REMOTE["data/remote/ — FirestoreSyncService<br/>(Firebase Firestore)"]
    LOCAL --> DB[("SQLite<br/>seniormove.db")]
    NET --> API(("API ViaCEP"))
    MODEL["model/ — Idoso, Exercicio,<br/>Notificacao + Doenca, Restricao,<br/>Disponibilidade"] -.usado por todas.-> REPO
```

| Camada | Pacote | Responsabilidade |
|---|---|---|
| Interface | `ui/` | Telas (Activities + XML) e adapters das listas. Não acessa o banco diretamente |
| Repositório | `repository/` | Única porta de entrada para os dados; une local e, no futuro, remoto |
| Dados locais | `data/local/` | Room: `AppDatabase` e DAOs com o CRUD |
| Dados remotos | `data/remote/` | Contrato da sincronização remota (implementação no T02) |
| Rede | `network/` | Retrofit consumindo a API ViaCEP (endereço pelo CEP) |
| Serviço nativo | `service/` | Canal e envio de notificações do Android |
| Modelo | `model/` | Entidades e regras do domínio puras e testáveis (`CatalogoSaude`, `IdadeValidador`) |

### Navegação entre telas (13 telas)
```mermaid
flowchart LR
    L[Login] --> M[Menu]
    L --> CC["Criar conta<br/>(novo Cuidador)"]
    L --> RS["Esqueci a senha<br/>(pergunta de segurança)"]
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
| **API ViaCEP** | API pública e gratuita, sem chave, que devolve o endereço de um CEP; pertinente ao cadastro do idoso | Dica do dia (Advice Slip): removida por não ser pertinente ao domínio |
| **Câmera (TakePicture + FileProvider)** | Recurso nativo simples: abre a câmera do sistema, sem pedir permissão, e guarda a foto no armazenamento do app | CameraX: mais código para o mesmo resultado |
| **Login local com hash** | Autenticação com dois perfis sem depender de servidor; a senha é guardada como SHA-256 | Firebase Auth: depende da nuvem |
| **NotificationCompat** | Recurso nativo pedido no escopo; compatível com versões antigas do Android | — |
| **Firebase Firestore** | Persistência remota sem servidor próprio, com plano gratuito e SDK Android oficial; só liga se o `google-services.json` existir | API REST própria: exigiria hospedar e manter um back-end |
| **Arquitetura em camadas + Repository** | Cumpre o requisito de separar interface, regra e dados, e permite trocar/adicionar a fonte remota sem mexer nas telas | Tudo dentro da Activity: rápido, mas difícil de testar e manter |

## 9. Cobertura dos requisitos mínimos do Projeto Integrador
| Requisito do guia | Situação atual |
|---|---|
| 6 telas funcionais | ✅ 13 telas |
| 2 perfis de acesso | ✅ Login com usuário e senha; perfis Cuidador e Administrador |
| CRUD em 2 entidades | ✅ Idoso e Exercício |
| Persistência local + remota | ✅ Local (Room) e remota (Firestore, cópia de ida) |
| 1 API externa | ✅ ViaCEP (Retrofit) |
| 1 recurso nativo | ✅ Notificações do Android |
| Código em camadas | ✅ ui / repository / data / network / service / model |
| Git com histórico distribuído, README e backlog | 🟡 README e backlog prontos; commits de todos os integrantes dependem do time |

### Testes automatizados (Lista L04)
Os testes unitários usam JUnit 4, rodam na JVM (sem emulador) e ficam em `app/src/test/java/com/seniormove/model/`:

| Classe de teste | Regra testada | Testes |
|---|---|---|
| `CatalogoSaudeTest` | Compatibilidade entre um exercício e as doenças e restrições do idoso (`CatalogoSaude`) | 12 |
| `IdadeValidadorTest` | Idade válida de idoso, de 60 a 130 anos (`IdadeValidador`) | 7 |

Cada classe tem um caminho feliz e casos de borda (valores nulos ou vazios, doença desconhecida, limites 59/60 e 130/131, idade zero ou negativa). Os métodos seguem o padrão `cenario_resultadoEsperado`. Para rodar: botão direito na classe de teste > Run. Os 19 testes passam.

## 10. Limitações conhecidas (assumidas nesta etapa)
- `allowMainThreadQueries()` ligado no Room: simplificação do protótipo; migrar para threads/ViewModel no T02.
- As contas criadas pelo app entram sempre como Cuidador; o Administrador promove alguém pela tela de Usuários. A recuperação de senha usa a pergunta de segurança (funciona offline, mas é mais fraca que um e-mail), e o hash é um SHA-256 simples (didático).
- O disparo de notificação é manual (usa o primeiro idoso ativo e o primeiro exercício).
- A nuvem é uma cópia de ida: o app não baixa dados do Firestore, e as regras do Firestore ficam em modo de teste.
- Os testes automatizados cobrem só as regras de negócio puras (`CatalogoSaude` e `IdadeValidador`); as telas, os repositórios e o banco ainda não têm testes automatizados.
