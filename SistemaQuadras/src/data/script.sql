--- criacao Banco de Dados --
use master;
go

create database SistemaQuadras
go

use SistemaQuadras
go 


-- tabela: pessoa -- 
create table pessoa(
    idPessoa int identity(1,1) primary key,
    nome varchar(100) not null,
    email varchar(100) not null,
    senha varchar(100) not null
)
go

-- tabela: cliente --
create table  cliente (
    idCliente int identity(1,1) primary key,
    idPessoa int not null,
    dataCadastro date default getdate(),
    status varchar (20),
    foreign key(idPessoa) references pessoa
)
go

-- tabela: funcionário -- 
create table funcionario (
    idFuncionario int identity(1,1) primary key,
    idPessoa int not null,
    foreign key (idPessoa) references pessoa(idPessoa)
);
go


-- tabela: categoria -- 
create table categoria (
    idCategoria int identity(1,1) primary key,
    nome varchar(50) not null,
    descricao varchar(200)
);
go


-- tabela tipo --
create table tipo (
    idTipo int identity(1,1) primary key,
    nome varchar(50) not null,
    descricao varchar(200)
);
go

-- tabela: quadra -- 
create table quadra(
    idQuadra int identity(1,1) primary key,
    nome varchar(50),
    idTipo int,
    idCategoria int,
    status varchar(20),
    foreign key (idTipo) references tipo(idTipo),
    foreign key (idCategoria) references categoria(idCategoria)
);
go

-- tabela: reserva --
create table reserva (
    idReserva int identity(1,1) primary key,
    idCliente int not null,
    idQuadra int not null,
    dataInicio datetime not null,
    dataFim datetime not null,
    status varchar(20),
    foreign key (idCliente) references cliente(idCliente),
    foreign key(idQuadra) references quadra(idQuadra)
);
go

-- tabela: metodo -- 
create table metodo (
    idMetodo int identity(1,1) primary key,
    status varchar(20)
);
go

-- tabela: pagamento -- 
create table pagamento (
    idPagamento int identity(1,1) primary key,
    valor decimal (10,2) not null,
    dataPagamento datetime default getdate(),
    status varchar(20),
    foreign key (idReserva) references reserva(idReserva),
    foreign key (idMetodo) references metodo(idMetodo)
);
go

-- tabela: notificacao --
create table notificacao (
    idNotificacao int identity(1,1) primary key,
    tipo varchar(50),
    dataEnvio datetime default getdate(),
    status varchar(20),
    foreign key (idPagamento) references pagamento(idPagamento)
);
go

-- inserts -- 

-- Tabela Pessoa --
insert into Pessoa (nome, email, senha)
values ('Samara Souza', 'samara.souza@gmail.com', '6584'),
      ('Gabriela Altomari', 'gabi.altomari@gmail.com', '5545'),
      ('Barbara Okasaki', 'barbara.ok@gmail.com', '9966');

-- Tabela Categoria --
insert into categoria (nome, descricao)
values ('Vôlei', 'Quadra de vôlei'),
       ('Futevôlei', 'Quadra de futevôlei'),
       ('Beach Tennis', 'Quadra de beach tennis');

-- Tabela Pagamento --
insert into metodo (nome, status)
values ('Cartão de Crédito', 'Ativo'),
       ('Boleto Bancário', 'Ativo'),
       ('Pix', 'Ativo');
