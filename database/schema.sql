create database sistemaAulas;
use sistemaaulas;

create table professor (
    id bigint auto_increment not null primary key,
    nome varchar(100) not null ,
    contato varchar(25) not null ,
    chave_pix varchar(100) not null ,
    valor_hora decimal(10,2) not null
);

create table aluno (
    id bigint auto_increment not null primary key ,
    nome_aluno varchar(100) not null ,
    nome_responsavel varchar(100) not null ,
    contato varchar(25) not null ,
    serie varchar(100) not null
);

create table pagamento (
    id bigint auto_increment not null primary key ,
    valor decimal(10,2) not null ,
    data_geracao datetime not null ,
    data_confirmacao datetime ,
    data_expiracao datetime not null ,
    status_pagamento varchar(30) not null
    default 'PAGAMENTO_PENDENTE'
    check (status_pagamento in ('PAGAMENTO_PENDENTE','PAGAMENTO_CONFIRMADO','PAGAMENTO_EXPIRADO','PAGAMENTO_CANCELADO' )) ,
    codigo_copia_e_cola varchar(512) not null ,
    aula_id bigint not null unique ,
    foreign key (aula_id) references aula(id)
);

create table aula (
    id bigint auto_increment not null primary key ,
    horario datetime not null ,
    local varchar(100) not null ,
    formato_aula varchar(25) not null
    check (formato_aula in ('PRESENCIAL','ONLINE')),
    status_aula varchar(50) not null
    default 'AGUARDANDO_PAGAMENTO'
    check (status_aula in ('AGUARDANDO_PAGAMENTO','AULA_REALIZADA','AULA_CANCELADA','AULA_MARCADA')) ,
    duracao_aula decimal(10,2) not null ,
    professor_id bigint not null ,
    aluno_id bigint not null ,
    foreign key (professor_id) references professor(id) ,
    foreign key (aluno_id) references aluno(id)
);



