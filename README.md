## 1-O que é o Spring Framework?

É um Framework de código aberto, utilizado principalmente no desenvolvimento web e sistemas corporativos. Surge como uma forma de ajudar o programador no gerenciamento de objetos e suas dependências de forma automatizada.

No Spring o container IoC faz esse trabalho, implementando os conceitos de IoC, que é um princípio de programação no qual o controle e criação de objetos passa a ser responsabilidade de um sistema externo e deixa de ser do programador. A DI nada mais é do que a técnica utilizada para implementar a IoC, consiste em fornecer a uma classe os objetos que ela precisa, em vez de fazer com que ela mesma crie esses objetos. Bean é um objeto Java que foi criado, configurado e passou a ser gerenciado pelo container do Spring.

## 2-Qual é a diferença entre Spring Framework e Spring Boot?

O Spring Framework é a base de tudo, ele fornece a infraestrutura e os recursos, como IoC, DI, módulos web e acesso a dados. Já o Spring Boot é uma ferramenta construída em cima do Spring que facilita a configuração e a inicialização das aplicações, ou seja, ele não substitui o Framework, apenas utiliza o ecossistema Spring de uma forma mais simples.

A auto-configuração consiste em o Spring Boot analisar as dependências presentes no projeto e configurar sozinho o que é necessário, sem o programador precisar escrever essa configuração. Os starters são conjuntos de dependências já prontos para uma funcionalidade, por exemplo, o starter web traz o Spring MVC, o Tomcat e o Jackson, com versões compatíveis entre si.

O servidor embutido faz com que o Tomcat venha dentro da própria aplicação, então não é preciso instalar um servidor separado. Isso, junto com o uso de convenções e valores padrão (como a porta 8080), resulta na redução de configurações, já que só precisamos alterar o que for diferente do padrão, normalmente no application.properties. Por fim, a aplicação é standalone, pois é empacotada em um único arquivo .jar que pode ser executado diretamente com java -jar.

## 3-O que significa API e o que caracteriza uma API REST?

API significa Application Programming Interface, e nada mais é do que um conjunto de regras e pontos de acesso que permitem que um software se comunique com outro sem precisar conhecer o seu funcionamento interno.

Uma API REST é aquela que segue o estilo arquitetural REST, no qual os dados são tratados como recursos identificados por URLs e manipulados através dos métodos do protocolo HTTP. Além disso, ela é stateless, ou seja, cada requisição leva todas as informações necessárias para ser processada.

Recurso: é a entidade do sistema que a API expõe, como o Quarto no SistemaHotel.
Endpoint: é a combinação de URL e método HTTP que dá acesso a um recurso, como GET /quartos/1.
Requisição: é a mensagem que o cliente envia ao servidor, contendo método, URL, cabeçalhos e, em alguns casos, um corpo.
Resposta: é a mensagem que o servidor devolve, contendo o status, cabeçalhos e, normalmente, o corpo.
HTTP: é o protocolo de comunicação utilizado na web para a troca dessas mensagens.
JSON: é o formato de texto, leve e simples, utilizado para representar os dados trocados.

## 4-Qual o papel de cada método HTTP e como eles se relacionam com o CRUD?

Cada método HTTP indica qual operação o cliente quer realizar sobre um recurso. O GET é utilizado para consultar dados sem alterá-los, o POST para criar um novo recurso, o PUT para atualizar um recurso que já existe e o DELETE para removê-lo.

Relacionando com o CRUD, temos:

CRUD	HTTP
CREATE	POST
READ	GET
UPDATE	PUT
DELETE	DELETE

## 5-Status HTTP e exemplos no SistemaHotel

Os status HTTP são códigos que o servidor devolve na resposta para informar o resultado da requisição.

Status	Significado	Exemplo no SistemaHotel
200 OK	A requisição foi realizada com sucesso	Um GET /quartos que retorna a lista de quartos
201 Created	Um novo recurso foi criado	Um POST /quartos que cadastra o quarto 201
204 No Content	Deu certo, mas não há conteúdo para devolver	Um DELETE /quartos/1 que remove o quarto
400 Bad Request	A requisição foi enviada de forma inválida	Um GET /quartos/tipo?tipo=LUXO, pois esse tipo não existe no enum
404 Not Found	O recurso solicitado não foi encontrado	Um GET /quartos/999, pois não existe quarto com esse id
500 Internal Server Error	Ocorreu um erro inesperado no servidor	Uma exceção não tratada no Service, como um NullPointerException

## 6-Qual biblioteca o Spring Boot utiliza para converter objetos Java em JSON?

A biblioteca normalmente utilizada é a Jackson. É ela que, de forma automática, transforma o objeto Java em JSON na hora de enviar a resposta e o JSON em objeto Java quando recebemos dados no corpo da requisição.

## 7-Anotações

Anotação	Onde é utilizada?	Para que serve?

@SpringBootApplication	Na classe principal	Marca a classe de inicialização da aplicação Spring Boot, reunindo @Configuration, @EnableAutoConfiguration e @ComponentScan

@RestController	Em classes (controllers)	Indica que a classe recebe requisições HTTP e que o retorno dos métodos faz parte da resposta

@RequestMapping	Em classes ou métodos	Define o caminho base das requisições, como o /quartos

@GetMapping	Em métodos	Faz o método ser executado quando chegar uma requisição GET

@PostMapping	Em métodos	Faz o método ser executado quando chegar uma requisição POST, utilizada para criar

@PutMapping	Em métodos	Faz o método ser executado quando chegar uma requisição PUT, utilizada para atualizar

@DeleteMapping	Em métodos	Faz o método ser executado quando chegar uma requisição DELETE, utilizada para remover

@PathVariable	Em parâmetros de métodos	Extrai um valor que está na própria URL, como o {id} de /quartos/10

@RequestParam	Em parâmetros de métodos	Lê um parâmetro da query string, como o ?tipo=DUPLO

@RequestBody	Em parâmetros de métodos	Converte o JSON enviado no corpo da requisição em um objeto Java

@Service	Em classes da camada de serviço	Informa ao Spring que a classe é um componente de serviço, que será criado e gerenciado como um Bean

## 8-Qual a diferença entre Controller, Service e Repository?

Essas três camadas existem para separar as responsabilidades da aplicação, de modo que cada uma faça apenas o seu papel.

Camada	Responsabilidade
Controller	Receber as requisições HTTP, chamar o Service e devolver a resposta, traduzindo o HTTP para chamadas Java
Service	Executar as regras de negócio, como validações e cálculos
Repository	Cuidar da persistência, ou seja, o acesso e o armazenamento dos dados

## 9-Qual a diferença entre IoC e DI? Por que o QuartoController não precisa executar new QuartoService()?

A Inversão de Controle é o princípio, no qual o controle sobre a criação e o ligamento dos objetos deixa de ser do programador e passa para o framework. A Injeção de Dependência é a técnica utilizada para colocar esse princípio em prática, consistindo em entregar para a classe as dependências de que ela precisa, em vez de ela mesma criá-las. Ou seja, a DI é uma forma de implementar a IoC.

O QuartoController não precisa executar new QuartoService() porque o QuartoService está anotado com @Service, então o Spring cria uma instância dele e a gerencia como um Bean. Quando o Spring vê que o construtor do controller recebe um QuartoService, ele injeta essa instância automaticamente. Com isso o controller não decide como nem quando o Service é criado, o que reduz o acoplamento entre as classes.

## 10-Por que não precisamos instalar manualmente um servidor Tomcat?

Porque o Spring Boot trabalha com servidor embutido. O starter web já traz o Tomcat como dependência do projeto, e a auto-configuração se encarrega de iniciá-lo junto com a aplicação, deixando-o escutando na porta 8080. Dessa forma, basta executar a aplicação, pelo ./mvnw spring-boot:run ou pela IDE, sem instalar um Tomcat externo e sem fazer deploy manual.

## 11-O que significa auto-configuration no Spring Boot?

A auto-configuration consiste no Spring Boot verificar quais bibliotecas estão no classpath do projeto e, a partir disso, configurar automaticamente os Beans necessários, sem que o programador precise escrever essa configuração. Se quisermos algo diferente do padrão, aí sim fazemos a alteração.

Neste projeto, o Spring Boot configurou automaticamente:

O servidor Tomcat embutido e o DispatcherServlet, que é responsável por encaminhar as requisições para os controllers.
A conversão entre objetos Java e JSON com o Jackson, que permite o @RequestBody e o retorno de objetos como Quarto nos endpoints.
