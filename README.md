<!--<a name="literalura">
    <img src="https://raw.githubusercontent.com/heryckmp/heryckmp/main/soft_cover.png" width="1480">
</a>-->

[![Contributors][contributors-shield]][contributors-url]
[![Forks][forks-shield]][forks-url]
[![Stargazers][stars-shield]][stars-url]
![personal][personal-shield]
[![Issues][issues-shield]][issues-url]
[![LinkedIn][linkedin-shield]][linkedin-url]
![Badge em Desenvolvimento](https://img.shields.io/static/v1?label=STATUS&message=Finalizado&color=GREEN&style=for-the-badge)

<!-- ![image](soft%20(1).png) -->



<!-- PROJECT LOGO -->
<div align="center">
   <img width="300" src="badge.png" alt="badge"/>
   <h3 align="center">Desafio ONE: Literalura</h3>

  <p align="center">
    Aplicação backend desenvolvida em Java e Spring Boot como parte de um desafio para praticar e solidificar meu conteúdo de estudo.
    <br />
    <a href="https://github.com/heryckmp/literalura/README.md"><strong>Explore a documentação »</strong></a>
    <br />
    <br />
  </p>
</div>



<!-- TABLE OF CONTENTS -->
<details>
  <summary>Índice</summary>
  <ol>
    <li>
      <a href="#about-the-project">Sobre o Projeto</a>
      <ul>
        <li><a href="#built-with">Construído Com</a></li>
      </ul>
    </li>
    <li>
      <a href="#getting-started">Começando</a>
      <ul>
        <li><a href="#prerequisites">Pré-requisitos</a></li>
        <li><a href="#installation">Instalação</a></li>
      </ul>
    </li>
    <li><a href="#usage">Uso</a></li>
    <!-- <li><a href="#deploy">Deploy</a></li> -->
    <li><a href="#roadmap">Roteiro</a></li>
    <li><a href="#license">Licença</a></li>
    <li><a href="#authors">Autores</a></li>
    <li><a href="#feedback">Feedback</a></li>
    <li><a href="#acknowledgments">Agradecimentos</a></li>
  </ol>
</details>



<!-- ABOUT THE PROJECT -->
## Sobre o Projeto

<div align="center">
    <img width=1000 src="diagram.png" alt="diagram"/>
</div>



<p align="justify">
   Neste desafio, criei um repositório completo de livros integrando dados da API <a href="https://gutendex.com/">Gutendex</a>. O processo envolveu a obtenção de dados de livros em formato JSON e a conversão desses dados em objetos Java para garantir uma manipulação e armazenamento perfeitos em um banco de dados PostgreSQL.
</p> 
<p align="justify">
   Para alcançar isso, utilizei o Spring Boot para lidar com os dados e otimizar as operações de backend. Os dados JSON foram mapeados para objetos de classe Java usando ferramentas como Jackson, permitindo manipulação e persistência eficazes de dados. O Spring Data JPA foi empregado para gerenciar interações com o banco de dados, fornecendo uma maneira limpa e eficiente de lidar com operações CRUD.
</p>

<div align="center">
    <img width=645 src="literalura.png" alt="UML Diagram"/>
</div>

<p align="justify">
   Para utilizar os dados extraídos do <a href="https://gutendex.com/">Gutendex</a>, empreguei a biblioteca <a href="https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-databind">Jackson</a> para converter a resposta JSON em objetos de classe Java gerenciáveis. Esses objetos foram então estruturados dentro do contexto Spring Boot para construir o banco de dados usando ORM, garantindo um manuseio e persistência de dados perfeitos.
</p> 

### Construído Com

* [![Java][Java]][Java-url]
* [![Spring][Spring]][Spring-url]
* [![PostgreSQL][PostgreSQL]][PostgreSQL-url]



<!-- GETTING STARTED -->
## Começando

Aqui estão alguns tópicos importantes sobre este projeto e como reproduzi-lo.

### Pré-requisitos

* [Docker](https://docs.docker.com/)
* [Docker Compose](https://docs.docker.com/compose/)

### Instalação

_Antes de iniciar esta aplicação em seu ambiente local, será necessário realizar algumas tarefas para reproduzir este projeto._

1. Clone o repositório
   ```shell
   git clone https://github.com/heryckmp/literalura.git
   ```
2. Configuração do banco de dados PostgreSQL
   ```shell
   sudo docker-compose up -d
   ```

## Funcionalidades

### Funcionalidades Básicas
- Buscar livros pelo título na API Gutendex
- Listar todos os livros registrados no banco de dados
- Listar todos os autores registrados
- Consultar autores vivos em um determinado ano
- Filtrar livros por idioma
- Listar os 10 livros mais baixados

### Novas Funcionalidades de Busca e Filtro
- **Busca por Intervalo de Anos**: Encontre livros publicados em um período específico
- **Busca por Gênero Literário**: Filtre livros por gêneros como romance, ficção científica, etc.
- **Busca por Número de Páginas**: Encontre livros com base no seu tamanho (número de páginas)
- **Busca por Formato**: Filtre livros disponíveis em formatos específicos (PDF, EPUB, etc.)
- **Busca por Nível de Dificuldade**: Encontre livros classificados por nível de dificuldade de leitura
- **Busca por Tópico/Assunto**: Filtre livros por temas específicos
- **Busca Avançada**: Combine múltiplos critérios para uma pesquisa refinada
- **Sistema de Recomendação**: Encontre livros similares baseados em autor e gênero
- **Top Livros por Gênero**: Veja os livros mais populares dentro de um gênero específico
- **Livros Recentemente Adicionados**: Descubra as adições mais recentes ao repositório



<!-- USAGE EXAMPLES -->
<!-- ## Uso -->

<!-- Deploy -->
<!-- ## Deploy -->


<!-- ROADMAP -->
## Roteiro

- [x] Requisição Http e Resposta Http para extrair dados da API
- [x] Converter dados JSON em classe java
- [x] Armazenar dados da resposta da API
- [x] Buscar todos os livros
- [x] Buscar todos os autores
- [x] Consulta JPQL para obter autores vivos em um ano específico
- [x] Consulta JPQL todos os livros por idioma
- [x] Listar os 10 livros mais baixados
- [x] Busca por intervalo de anos
- [x] Busca por gênero literário
- [x] Busca por número de páginas
- [x] Busca por formato disponível
- [x] Busca por nível de dificuldade
- [x] Busca por tópico/assunto
- [x] Busca avançada com múltiplos critérios
- [x] Sistema de recomendação de livros similares
- [x] Ranking de livros por gênero



<!-- LICENSE -->
## Licença

Distribuído sob a Licença MIT. Veja `LICENSE.txt` para mais informações.



## Autores

- [@heryckmp](https://github.com/heryckmp)

## Feedback

Se você tiver algum feedback, entre em contato comigo em erickmoreira-dev@github.io

> Link do Projeto: [https://github.com/heryckmp/literalura](https://github.com/heryckmp/literalura)


<!-- ACKNOWLEDGMENTS -->
## Agradecimentos
* [Gutendex](https://gutendex.com/)
* [Como analisar string JSON com Jackson](https://mkyong.com/java/jackson-how-to-parse-json/)



<!-- MARKDOWN LINKS & IMAGES -->
<!-- https://www.markdownguide.org/basic-syntax/#reference-style-links -->
[contributors-shield]: https://img.shields.io/github/contributors/heryckmp/literalura.svg?style=for-the-badge
[contributors-url]: https://github.com/heryckmp/literalura/graphs/contributors
[issues-shield]: https://img.shields.io/github/issues/heryckmp/literalura.svg?style=for-the-badge
[issues-url]: https://github.com/heryckmp/literalura/issues
[forks-shield]: https://img.shields.io/github/forks/heryckmp/literalura.svg?style=for-the-badge
[forks-url]: https://github.com/heryckmp/literalura/network/members
[stars-shield]: https://img.shields.io/github/stars/heryckmp/literalura.svg?style=for-the-badge
[stars-url]: https://github.com/heryckmp/literalura/stargazers
[license-shield]: https://img.shields.io/github/license/othneildrew/Best-README-Template.svg?style=for-the-badge
[license-url]: https://github.com/heryckmp/literalura/blob/master/LICENSE
[linkedin-shield]: https://img.shields.io/badge/-LinkedIn-black.svg?style=for-the-badge&logo=linkedin&colorB=555
[linkedin-url]: https://www.linkedin.com/in/erick-moreira-112b3819b/
[personal-shield]: https://img.shields.io/static/v1?label=ORACLE_ONE&message=ALURA&color=2e3643&style=for-the-badge&colorB=555

<!-- Stack Shields -->
[Java]: https://img.shields.io/badge/Java-E02027?style=for-the-badge&logo=java&logoColor=ffffff
[Java-url]: https://www.java.com/en/
[Spring]: https://img.shields.io/badge/SrpingBoot-6DB33F?style=for-the-badge&logo=springboot&logoColor=ffffff
[Spring-url]: https://spring.io/projects/spring-boot
[PostgreSQL]: https://img.shields.io/badge/POSTGRESQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=ffffff
[PostgreSQL-url]: https://www.postgresql.org/
