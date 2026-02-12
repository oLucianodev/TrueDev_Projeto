🚀 TrueDev – API REST com Java e Spring Boot

Projeto desenvolvido no módulo TrueDev, com foco na construção de uma API REST estruturada, aplicando fundamentos sólidos de desenvolvimento back-end, organização em camadas e integração com banco de dados relacional.

O principal objetivo foi consolidar conceitos de engenharia de software, modelagem de dados e implementação de regras de negócio, indo além da simples funcionalidade do código.

⸻

🎯 Objetivo do Projeto

Desenvolver uma API organizada e escalável, aplicando:
	•	Arquitetura em camadas (Controller, Service, Repository)
	•	Separação clara de responsabilidades
	•	Implementação de regras de negócio na camada de serviço
	•	Persistência com JPA/Hibernate
	•	Modelagem relacional com integridade referencial (PK/FK)
	•	Padronização de respostas HTTP

⸻

🧱 Tecnologias Utilizadas
	•	Java
	•	Spring Boot
	•	Spring Web
	•	Spring Data JPA
	•	MySQL
	•	Maven
	•	Git

⸻

🏗️ Arquitetura

O projeto foi estruturado seguindo boas práticas de desenvolvimento backend:
	•	Controller → Camada responsável pelos endpoints e comunicação HTTP
	•	Service → Camada responsável pela lógica de negócio
	•	Repository → Camada de acesso a dados utilizando JPA
	•	Entity (Model) → Representação das entidades do banco de dados
	•	DTO (quando aplicado) → Transferência estruturada de dados

Essa organização facilita manutenção, testes e evolução do sistema.

⸻

🔌 Funcionalidades Implementadas
	•	Cadastro de entidades
	•	Consulta por ID e listagem geral
	•	Atualização de registros
	•	Exclusão com validações básicas
	•	Integração completa com banco de dados relacional
	•	Tratamento básico de erros e retornos HTTP adequados

⸻

🗃️ Banco de Dados
	•	Modelagem relacional estruturada
	•	Uso de chave primária (PK)
	•	Uso de chave estrangeira (FK)
	•	Mapeamento de relacionamentos com JPA
	•	Foco em consistência e integridade dos dados

⸻

▶️ Como Executar

Pré-requisitos
	•	Java 17 ou superior
	•	MySQL
	•	Maven

Execução
	1.	Clone o repositório
	2.	Configure as credenciais do banco no application.properties
	3.	Execute o comando:mvn spring-boot:run
A aplicação será iniciada localmente na porta padrão 8080.

⸻

📌 Principais Aprendizados
	•	Estruturação de APIs REST
	•	Aplicação de arquitetura em camadas
	•	Separação entre regra de negócio e acesso a dados
	•	Modelagem relacional
	•	Uso prático do Spring Boot e JPA
	•	Organização e versionamento com Git

⸻

🔮 Próximas Evoluções
	•	Implementação de validações mais robustas
	•	Tratamento global de exceções
	•	Documentação com Swagger/OpenAPI
	•	Implementação de autenticação e autorização
	•	Criação de testes automatizados

⸻

👨‍💻 Desenvolvido por

Luciano Simão de Souza Junior
Estudante de Ciência da Computação
Foco em Desenvolvimento Backend com Java
