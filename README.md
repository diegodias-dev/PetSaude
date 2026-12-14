# PetSaude

ALUNO: Diego Dias de Oliveira
Desenvolvimento de Sistemas - II Semestre
Turma: 1016662



# 🐾 PetSaúde

## Sobre o projeto

O PetSaúde é um aplicativo Android criado para ajudar no controle de vacinas de animais domésticos.

A ideia do aplicativo é facilitar o acompanhamento das vacinas aplicadas e das próximas doses. Os dados ficam salvos no próprio celular utilizando SQLite.

## Tecnologias utilizadas

- Java
- XML
- Android Studio
- SQLite
- RecyclerView
- JUnit
- Git e GitHub

## Funcionalidades

- Cadastrar vacinas.
- Listar vacinas cadastradas.
- Buscar registros por ID.
- Editar vacinas.
- Excluir vacinas com confirmação.
- Validar os dados informados.

## Requisitos funcionais

| ID | Descrição |
|---|---|
| RF01 | O app deve permitir cadastrar vacinas. |
| RF02 | O app deve listar as vacinas cadastradas. |
| RF03 | O app deve buscar registros por ID. |
| RF04 | O app deve permitir editar vacinas. |
| RF05 | O app deve permitir excluir vacinas com confirmação. |
| RF06 | O app deve validar os campos obrigatórios e as datas. |
| RF07 | O app deve manter os dados salvos após fechar o aplicativo ou girar a tela. |

## Telas do aplicativo

O aplicativo possui três telas:

- **Tela inicial:** acesso ao cadastro e à listagem.
- **Tela de cadastro:** preenchimento e edição dos dados da vacina.
- **Tela de listagem:** visualização, edição e exclusão dos registros.

A navegação entre as telas foi feita utilizando Intent explícita e os layouts foram desenvolvidos em XML.

## Organização do projeto

O código foi separado em classes e pacotes para facilitar a organização.

| Classe | Função |
|---|---|
| MainActivity | Tela inicial. |
| tela_cadastro | Cadastro e edição. |
| tela_listagem | Listagem e exclusão. |
| Vacina | Modelo dos dados. |
| DatabaseHelper | Criação e atualização do banco. |
| VacinaDAO | Operações do CRUD. |
| VacinaAdapter | Exibição da lista. |
| VacinaValidator | Validação dos dados. |
| DadosInvalidosException | Exceção personalizada. |

## Banco de dados

Foi utilizado o SQLite para salvar os registros.

**Banco:** petsaude.db

**Tabela:** vacinas

**Versão:** 2

Campos da tabela:

- id
- nome_tutor
- nome_pet
- microchip
- nome_vacina
- data_aplicacao
- proxima_dose
- observacao

A criação e atualização do banco são feitas pela classe DatabaseHelper, utilizando SQLiteOpenHelper.

## CRUD

As operações do banco foram desenvolvidas na classe VacinaDAO.

| Operação | Método |
|---|---|
| Cadastrar | cadastrar() |
| Listar | listar() |
| Buscar | buscarPorId() |
| Editar | editar() |
| Excluir | excluir() |

Foram utilizados ContentValues e parâmetros nas consultas SQL.

## Validação dos dados

Os campos de nome do tutor, nome do pet, nome da vacina e datas são obrigatórios.

A data da próxima dose não pode ser anterior à data de aplicação.

O microchip e as observações são opcionais.

Quando algum dado é inválido, o aplicativo apresenta uma mensagem ao usuário. Os erros do banco são tratados com try/catch e registrados no Logcat.

## Testes unitários

Foram realizados quatro testes utilizando JUnit.

| Teste | Resultado |
|---|---|
| testarNomePetVazio | Aprovado |
| testarNomeVacinaVazio | Aprovado |
| testarDataInvalida | Aprovado |
| testarVacinaValida | Aprovado |

Todos os testes foram executados com sucesso.

Comando utilizado no terminal:

`.\gradlew.bat testDebugUnitTest`

## Matriz de rastreabilidade

| Requisito | Classes | Teste |
|---|---|---|
| RF01 | tela_cadastro, VacinaDAO | Cadastro manual |
| RF02 | tela_listagem, VacinaAdapter, VacinaDAO | Listagem manual |
| RF03 | VacinaDAO, tela_cadastro | Busca por ID |
| RF04 | tela_cadastro, VacinaDAO | Edição manual |
| RF05 | tela_listagem, VacinaDAO | Exclusão e confirmação |
| RF06 | VacinaValidator, DadosInvalidosException | Testes JUnit |
| RF07 | DatabaseHelper, VacinaDAO | Persistência dos dados e rotação |

## Depuração

Foi utilizado o Debugger do Android Studio para acompanhar a execução do código e verificar os valores das variáveis durante o cadastro.

Registro do defeito:

- Problema: [Informar o problema encontrado.]
- Localização: [Informar a classe e o método.]
- Correção: [Informar como foi resolvido.]

Também foi utilizado Javadoc na DAO e na classe de validação.

## Como executar

1. Baixar ou clonar o projeto.
2. Abrir no Android Studio.
3. Sincronizar o Gradle.
4. Selecionar um emulador.
5. Executar o aplicativo.

## Conclusão

Durante o desenvolvimento do PetSaúde, pude colocar em prática alguns conhecimentos adquiridos em sala de aula, principalmente Java, SQLite e desenvolvimento Android.

Tive algumas dificuldades durante o desenvolvimento, mas consegui realizar as funcionalidades propostas e executar os testes unitários.

## Autor

**Diego Dias de Oliveira**

Curso: Análise e Desenvolvimento de Sistemas.

Projeto acadêmico.



############
                                  Instalação no celular   

1 - O aplicativo também pode ser instalado diretamente em um celular Android.

2 - Baixar o arquivo install_petsaude.apk.

3 - Permitir a instalação de fontes desconhecidas, caso seja solicitado.

4 - Instalar e abrir o aplicativo.