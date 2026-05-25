# atividade-spring-security

1 - Spring Security é basicamente uma dependencia para gerenciar e controlar a segurança do projeto, definindo como os usuários acessam o sistema e como eles podem interagir com o mesmo

2 - serve para desativar a proteção contra ataques de falsificação, é uma função stateless, usado para aplicações restful

3 - instrui a aplicação a nunca criar uma requisição http para guardar o estado do usuario que faz a requisição, isso garante que toda requisição é tratada de forma independente 

4 - Permite acesso sem autenticação, qualquer pessoa com acesso ao endpoint pode realizar requisições 

5 - define quais rotas, urls serão afetadas pelas funções de spring security

6 - Garante que qualque rota não mapeada necessite de autenticação, funciona como um bloqueio geral de rotas não mapeadas

7 - Uma api que não guarda o estado da sessão, todas as requisições deve conter informações de autenticação, como um token JWT

8 - configura o spring security para não criar nenhuma sessão HTTP, tornando a API stateless, cada requisição deve ser autenticadas