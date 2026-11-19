# SeniorMove — Sistema de Notificação e Acompanhamento de Exercícios para Idosos

O **SeniorMove** é um aplicativo móvel nativo em Android desenvolvido para auxiliar cuidadores (familiares ou profissionais) e administradores no acompanhamento da rotina de exercícios físicos de idosos. O aplicativo dispara notificações reais para lembrar os horários das atividades, respeitando as restrições de saúde registradas para cada idoso e permitindo o acompanhamento do histórico de adesão.

---

## Funcionalidades Principais

- **Dois Perfis de Acesso:**
  - **Administrador:** Gerenciamento completo do sistema (cadastro de idosos, controle de exercícios e notificações).
  - **Cuidador:** Visualização de idosos, disparo de lembretes e acompanhamento da rotina.
- **Gestão de Idosos (CRUD):** Cadastro e atualização de informações como nome, idade, telefone e status (ativo/inativo). A idade só é aceita entre **60 e 130 anos** (regra `IdadeValidador`), com mensagem de erro fora dessa faixa.
- **Catálogo de Exercícios (CRUD):** Gerenciamento de exercícios com nome, descrição, duração e categoria.
- **Notificações Nativas do Android:** Disparo de lembretes reais no dispositivo para execução dos exercícios.
- **Ações Rápidas na Notificação:** Botão de confirmação direto na notificação e painel com histórico e métricas de adesão (pendentes vs. confirmadas).
- **Módulo de Saúde & Restrições:** Registro de doenças e restrições por idoso, bloqueando o disparo de exercícios incompatíveis.
- **Contato Rápido:** Integração com os recursos nativos do dispositivo para efetuar ligações ou enviar SMS diretamente para o idoso ou responsável.
- **Login com Senha (offline):** usuário e senha (guardada com hash SHA-256) definem o perfil; funciona sem internet. A tela de login tem **Criar conta** (novo Cuidador, com pergunta de segurança), **Esqueci a senha** (recuperação pela pergunta de segurança) e atalhos de demonstração para os dois perfis.
- **Perfis com permissões diferentes:** o Administrador gerencia usuários, exercícios e idosos (inclusive exclui) e envia dados para a nuvem; o Cuidador cadastra idosos, preenche a saúde, dispara lembretes e usa o contato rápido, mas não exclui nem edita exercícios.
- **Tela de Usuários (só Administrador):** lista as contas, muda o perfil e redefine senhas. O Menu mostra quem está logado e o que o perfil pode fazer.
- **Foto do Idoso (Câmera):** a câmera do celular tira a foto no cadastro; ela aparece nas listas e na notificação.
- **Endereço pelo CEP (API externa ViaCEP):** no cadastro do idoso, o CEP preenche rua, bairro e cidade.
- **Nuvem (Firebase Firestore):** cópia dos idosos e exercícios na nuvem a cada salvamento (opcional).

---

## Tecnologias e Arquitetura

- **Linguagem:** Java
- **Ambiente de Desenvolvimento:** Android Studio
- **Persistência Local:** SQLite através da biblioteca Room (`AppDatabase`, DAOs e Repositories)
-
 
*
*
P
e
r
s
i
s
t
ê
n
c
i
a
 
R
e
m
o
t
a
:
*
*
 
F
i
r
e
b
a
s
e
 
F
i
r
e
s
t
o
r
e
 
(
`
F
i
r
e
s
t
o
r
e
S
y
n
c
S
e
r
v
i
c
e
`
)
,
 
c
ó
p
i
a
 
d
e
 
i
d
a
;
 
s
ó
 
l
i
g
a
 
s
e
 
e
x
i
s
t
i
r
 
o
 
`
g
o
o
g
l
e
-
s
e
r
v
i
c
e
s
.
j
s
o
n
`
- **Recursos Nativos:** Notificações (`NotificationManager` / `NotificationHelper`), câmera (`TakePicture` + `FileProvider`) e Intent para chamadas/SMS
- **Comunicação em Rede:** Retrofit consumindo a API ViaCEP
- **Testes:** JUnit 4 (testes unitários das regras de negócio em `app/src/test/`)
- **UI/UX:** Layouts XML, Material Design, Suporte a Modo Claro/Escuro e navegação por Cards e Floating Action Buttons

---

## Estrutura do Projeto

app/src/main/java/com/seniormove/
├── model/          # Entidades Room (Idoso, Exercicio, Notificacao, Usuario) e CatalogoSaude (doenças e restrições)
├── data/
│   ├── local/      # Banco de dados local (Room AppDatabase, DAOs)
│   └── remote/     # Contratos e serviços para sincronização remota
├── network/        # Configuração do Retrofit e chamadas de API externa
├── repository/     # Camada de repositório (abstração e união das fontes de dados)
├── service/        # Serviços nativos (NotificationHelper para notificações)
├── util/           # FotoUtil (reduz e mostra a foto do idoso)
└── ui/             # Interfaces com o usuário (Activities, Adapters e gerenciamento de layouts)


---

## Como Executar o Projeto

1. Clone este repositório ou baixe os arquivos em sua máquina.
2. Abra o **Android Studio**.
3. Selecione a opção **Open** e navegue até a pasta raiz do projeto.
4. Aguarde a sincronização do **Gradle** e o download das dependências.
5. Crie ou selecione um emulador (AVD) rodando **Android 7.0 (API 24)** ou superior (ou conecte um dispositivo físico via Depuração USB).
6. Execute o projeto clicando no botão **Run **.

> **Contas de demonstração:** `admin` / `admin123` (Administrador) e `cuidador` / `cuidador123` (Cuidador), criadas na primeira abertura; na tela de login há botões que entram com elas. Se uma senha for redefinida, o botão de demonstração correspondente deixa de funcionar.

---

## Nuvem (Firebase) — opcional

O app funciona sem a nuvem. Para ligá-la:

1. No console do Firebase (console.firebase.google.com), crie um projeto e adicione um app Android com o pacote `com.seniormove`.
2. Baixe o `google-services.json` e coloque na pasta `app/` (ele não vai para o Git; cada integrante precisa de uma cópia).
3. Em **Firestore Database**, crie o banco em modo de teste.
4. Sincronize o Gradle e rode. Na tela de Menu deve aparecer **Nuvem: conectada**. O botão **Enviar dados para a nuvem** envia tudo o que já estava cadastrado.

Os dados aparecem no console, nas coleções `idosos` e `exercicios`.

---

## Testes Automatizados

Os testes unitários (JUnit 4) ficam em `app/src/test/java/com/seniormove/model/` e rodam na JVM, sem emulador:

- `CatalogoSaudeTest` (12 testes): regra que decide se um exercício é compatível com as doenças e restrições do idoso.
- `IdadeValidadorTest` (7 testes): regra de idade do cadastro, de 60 a 130 anos.

Para rodar, clique com o botão direito na classe de teste no Android Studio e escolha **Run**. Os nomes dos métodos seguem o padrão `cenario_resultadoEsperado`.

---

## Documentação Complementar

- `ESCOPO.md` — Descrição do problema, público-alvo, proposta de valor e cobertura de requisitos.
- `BACKLOG.md` — Organização de tarefas, frentes de trabalho e distribuição das atividades entre os integrantes da equipe.
- `docs/DOCUMENTACAO.md` — Detalhamento técnico dos requisitos funcionais, não funcionais


Alunos: Marcos André, Arthur Lacerda, Filipe Cordeiro e Kenneth
