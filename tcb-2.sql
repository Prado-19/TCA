drop database if exists tcb;
create database tcb;
use tcb;

create table player(
	id_player int not null default 1 primary key check (id_player = 1),
    posicao_x int DEFAULT 42,
    posicao_y int DEFAULT 11,
    direcao_player varchar(10) DEFAULT "down",
    moedas int DEFAULT 0,
    nome varchar(50) not null,
    tamanho_inventario int check (tamanho_inventario = 25)
);

create table configuracao(  
	id_configuracao int not null default 1 primary key check (id_configuracao = 1),
    musica int DEFAULT 4,
    efeito_sonoro int DEFAULT 4
);

create table item(
	id_item int not null AUTO_INCREMENT primary key,
    nome_item varchar(30) not null,
    tipo int not null,
    preco int DEFAULT 4
);