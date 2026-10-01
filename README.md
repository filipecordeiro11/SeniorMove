# SeniorMove — Sistema de Notificação e Acompanhamento de Exercícios para Idosos

O **SeniorMove** é um aplicativo móvel nativo em Android desenvolvido para auxiliar cuidadores (familiares ou profissionais) e administradores no acompanhamento da rotina de exercícios físicos de idosos. O aplicativo dispara notificações reais para lembrar os horários das atividades, respeitando as restrições de saúde registradas para cada idoso e permitindo o acompanhamento do histórico de adesão.

---

## Funcionalidades Principais

- **Dois Perfis de Acesso:**
  - **Administrador:** Gerenciamento completo do sistema (cadastro de idosos, controle de exercícios e notificações).
  - **Cuidador:** Visualização de idosos, disparo de lembretes e acompanhamento da rotina.
- **Gestão de Idosos (CRUD):** Cadastro e atualização de informações como nome, idade, telefone e status (ativo/inativo).
- **Catálogo de Exercícios (CRUD):** Gerenciamento de exercícios com nome, descrição, duração e categoria.
- **Notificações Nativas do Android:** Disparo de lembretes reais no dispositivo para execução dos exercícios.
- **Ações Rápidas na Notificação:** Botão de confirmação direto na notificação e painel com histórico e métricas de adesão (pendentes vs. confirmadas).
- **Módulo de Saúde & Restrições:** Registro de doenças e restrições por idoso, bloqueando o disparo de exercícios incompatíveis.
- **Contato Rápido:** Integração com os recursos nativos do dispositivo para efetuar ligações ou enviar SMS diretamente para o idoso ou responsável.

---

## Tecnologias e Arquitetura

- **Linguagem:** Java
- **Ambiente de Desenvolvimento:** Android Studio
- **Persistência Local:** SQLite através da biblioteca Room (`AppDatabase`, DAOs e Repositories)
- **Recursos Nativos:** Android Push Notifications (`NotificationManager` / `NotificationHelper`) e Intent para chamadas/SMS
- **Comunicação em Rede:** Retrofit (estrutura de integração com APIs REST)
- **UI/UX:** Layouts XML, Material Design, Suporte a Modo Claro/Escuro e navegação por Cards e Floating Action Buttons

---

## Estrutura do Projeto

app/src/main/java/com/seniormove/
├── model/          # Entidades Room (Idoso, Exercicio, Notificacao) e modelos de apoio (Doenca, Restricao)
├── data/
│   ├── local/      # Banco de dados local (Room AppDatabase, DAOs)
│   └── remote/     # Contratos e serviços para sincronização remota
├── network/        # Configuração do Retrofit e chamadas de API externa
├── repository/     # Camada de repositório (abstração e união das fontes de dados)
├── service/        # Serviços nativos (NotificationHelper para notificações)
└── ui/             # Interfaces com o usuário (Activities, Adapters e gerenciamento de layouts)


---

## Como Executar o Projeto

1. Clone este repositório ou baixe os arquivos em sua máquina.
2. Abra o **Android Studio**.
3. Selecione a opção **Open** e navegue até a pasta raiz do projeto.
4. Aguarde a sincronização do **Gradle** e o download das dependências.
5. Crie ou selecione um emulador (AVD) rodando **Android 7.0 (API 24)** ou superior (ou conecte um dispositivo físico via Depuração USB).
6. Execute o projeto clicando no botão **Run **.

> **Nota de Teste:** Na tela inicial de Login, selecione o perfil **Administrador** para ter acesso irrestrito a todas as funcionalidades e cadastros do aplicativo.

---

## Documentação Complementar

- `ESCOPO.md` — Descrição do problema, público-alvo, proposta de valor e cobertura de requisitos.
- `BACKLOG.md` — Organização de tarefas, frentes de trabalho e distribuição das atividades entre os integrantes da equipe.
- `docs/DOCUMENTACAO.md` — Detalhamento técnico dos requisitos funcionais, não funcionais


Alunos: Marcos André, Arthur Lacerda, Filipe Cordeiro e Kenneth
