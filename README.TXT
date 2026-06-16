# CRUD com ORMLite e SQLite - Classe Orcamento


## Estrutura do Projeto

### Database.java

Responsável por gerenciar a conexão com o banco de dados SQLite.

### Orcamento.java

Classe modelo (entidade) utilizada para representar um orçamento.

### OrcamentoRepository.java

Classe responsável pelas operações de persistência dos dados (CRUD).


## Operação CREATE

Criação de um novo orçamento e armazenamento no banco de dados.

![](prints/2.png)
![](prints/5.1.png)
![](prints/5.2.png)
## Operação READ (loadAll)

Consulta de todos os registros armazenados no banco.

![](prints/creat1.png)

## Operação READ (loadFromId)

Consulta de um orçamento específico utilizando seu identificador.

![](prints/creat2.png)


## Operação UPDATE

Atualização dos dados de um orçamento já existente.

![](prints/update1.png)
![](prints/update2.png)

## Operação DELETE

Remoção de um orçamento do banco de dados.

![](prints/delete1.png)
![](prints/delete2.png)

## Banco de Dados SQLite

Visualização da tabela criada automaticamente pelo ORMLite no SQLite.

![](prints/a.png)



