create database Xadrez_escolar;

use Xadrez_escolar;

create table Partida(
    id bigint primary key identity(1,1),
    mesaNumero int not null,
    jogadorBrancas varchar(15) not null,
    jogadorNegras varchar(15) not null,
    vencedor varchar(8) not null,
    tempoGastoMinutos int not null ,
    finalizada bit not null ,
    constraint chk_vencedor check (vencedor in ('BRANCAS', 'NEGRAS', 'EMPATE', 'PENDENTE')),
    constraint chk_tempo check (tempoGastoMinutos >= 0)
);

create procedure sp_iniciar_partida
    @mesa int,
    @brancas varchar(15),
    @pretas varchar(15)
as
begin
insert into Partida(mesaNumero,
                           jogadorBrancas,
                           jogadorNegras,
                           vencedor,
                           tempoGastoMinutos,
                           finalizada)
values (@mesa,
        @brancas,
        @pretas,
        'PENDENTE',
        0,
        0);
end;

create procedure sp_finalizar_partida
    @id bigint,
    @vencedor varchar(8),
    @tempo int
as
begin
update Partida
set vencedor = @vencedor,
    tempoGastoMinutos = @tempo,
    finalizada = 1
where id = @id;
end;
 
create procedure sp_buscar_partida
    @id bigint
as
begin
select * from Partida
         where id = @id;
end;

create procedure sp_buscar_partidas_jogador
    @jogador varchar(15)
as
begin
select * from Partida
         where jogadorBrancas = @jogador
            or jogadorNegras = @jogador;
end;

create procedure sp_listar_partidas
as
begin
select * from Partida
         order by mesaNumero;
end;

create procedure sp_listar_partidas_pendentes
as
begin
select * from Partida
         where finalizada = 0
         order by mesaNumero;
end;