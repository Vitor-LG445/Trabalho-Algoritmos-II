-- MySQL Workbench Forward Engineering
DROP DATABASE IF EXISTS sistema_agendamento;

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema sistema_agendamento
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema sistema_agendamento
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `sistema_agendamento` DEFAULT CHARACTER SET utf8 ;
USE `sistema_agendamento` ;

-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Cliente`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Cliente` (
  `idCliente` INT NOT NULL AUTO_INCREMENT,
  `Nome` VARCHAR(80) NOT NULL,
  `cpf` CHAR(11) NULL,
  `Email` VARCHAR(80) NULL,
  `DDD` CHAR(2) NULL,
  `Telefone` CHAR(9) NULL,
  `Cidade` VARCHAR(50) NULL,
  `Rua` VARCHAR(50) NULL,
  `Numero` VARCHAR(7) NULL,
  `Referencia` VARCHAR(200) NULL,
  PRIMARY KEY (`idCliente`),
  UNIQUE INDEX `cpf_UNIQUE` (`cpf` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Prestador`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Prestador` (
  `idPrestador` INT NOT NULL AUTO_INCREMENT,
  `Nome` VARCHAR(80) NOT NULL,
  `CPF` CHAR(11) NOT NULL,
  `Email` VARCHAR(80) NOT NULL,
  `DDD` CHAR(2) NULL,
  `Telefone` CHAR(9) NULL,
  PRIMARY KEY (`idPrestador`),
  UNIQUE INDEX `cpf_UNIQUE` (`cpf` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Agendamento`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Agendamento` (
  `idAgendamento` INT NOT NULL AUTO_INCREMENT,
  `Valor_Pago` DECIMAL(8,2) NULL,
  `Data` DATE NOT NULL,
  `Horario` TIME NOT NULL,
  `idCliente` INT NOT NULL,
  `idPrestador` INT NOT NULL,
  `Desloca` ENUM('SIM', 'NÃO') NOT NULL DEFAULT 'NÃO',
  `Status` ENUM('EM_ANDAMENTO', 'CANCELADO', 'REALIZADO') NOT NULL DEFAULT 'EM_ANDAMENTO',
  PRIMARY KEY (`idAgendamento`),
  INDEX `fk_cliente_agendamentos_idx` (`idCliente` ASC) VISIBLE,
  INDEX `fk_prestador_agendamentos_idx` (`idPrestador` ASC) VISIBLE,
  CONSTRAINT `fk_cliente_agendamentos`
    FOREIGN KEY (`idCliente`)
    REFERENCES `sistema_agendamento`.`Cliente` (`idCliente`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_prestador_agendamentos`
    FOREIGN KEY (`idPrestador`)
    REFERENCES `sistema_agendamento`.`Prestador` (`idPrestador`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Servico`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Servico` (
  `idServico` INT NOT NULL AUTO_INCREMENT,
  `Nome` VARCHAR(100) NOT NULL,
  `Preco` DECIMAL(8,2) NOT NULL,
  `TaxaDeslocamento` DECIMAL(8,2) NOT NULL DEFAULT 0,
  `Descricao` VARCHAR(255) NULL,
  `DuracaoEstimada` TINYINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`idServico`),
  UNIQUE INDEX `Nome_UNIQUE` (`Nome` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`ServicosAgendados`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`ServicosAgendados` (
  `idServico` INT NOT NULL,
  `idAgendamento` INT NOT NULL,
  `ValorServico` DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (`idServico`, `idAgendamento`),
  INDEX `fk_agendameno_servico_idx` (`idAgendamento` ASC) VISIBLE,
  CONSTRAINT `fk_servicos_agendados`
    FOREIGN KEY (`idServico`)
    REFERENCES `sistema_agendamento`.`Servico` (`idServico`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_agendameno_servico`
    FOREIGN KEY (`idAgendamento`)
    REFERENCES `sistema_agendamento`.`Agendamento` (`idAgendamento`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`ServicosPrestadores`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`ServicosPrestadores` (
  `idServicos` INT NOT NULL,
  `idPrestador` INT NOT NULL,
  PRIMARY KEY (`idServicos`, `idPrestador`),
  INDEX `fk_prestadores_servico_idx` (`idPrestador` ASC) VISIBLE,
  CONSTRAINT `fk_prestadores_servico`
    FOREIGN KEY (`idPrestador`)
    REFERENCES `sistema_agendamento`.`Prestador` (`idPrestador`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_servicos_prestador`
    FOREIGN KEY (`idServicos`)
    REFERENCES `sistema_agendamento`.`Servico` (`idServico`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;

DELIMITER $$
CREATE PROCEDURE cadastrarCliente(
	IN nome_pc VARCHAR(80),
    IN cpf_pc CHAR(11),
    IN email_pc VARCHAR(70),
    IN ddd_pc CHAR(2),
    IN telefone_pc CHAR(9),
    IN cidade_pc VARCHAR(50),
	IN rua_pc VARCHAR(50),
    IN numero_pc VARCHAR(7),
    IN referencia_pc VARCHAR(200),
    OUT clienteId INT
)
BEGIN

DECLARE EXIT HANDLER FOR SQLEXCEPTION
BEGIN
	ROLLBACK;
END;

START TRANSACTION;
	INSERT INTO cliente(nome, cpf, email, DDD, Telefone, Cidade, Rua, Numero, Referencia)
	VALUES(nome_pc, cpf_pc, email_pc, ddd_pc, telefone_pc, cidade_pc, rua_pc, numero_pc, referencia_pc);
    
    SET clienteId = LAST_INSERT_ID();
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarPrestador(
	IN nome_pc VARCHAR(80),
    IN cpf_pc CHAR(11),
    IN email_pc VARCHAR(70),
    IN ddd_pc CHAR(2),
    IN telefone_pc CHAR(9),
    OUT prestadorId INT
)
BEGIN
	
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
    
    START TRANSACTION;
	INSERT INTO prestador(nome, cpf, email, DDD, Telefone)
	VALUES (nome_pc, cpf_pc, email_pc, ddd_pc, telefone_pc);
   
    
    SET prestadorId = LAST_INSERT_ID();
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarServico(
	IN nome_pc VARCHAR(100),
    IN preco_pc DECIMAL(8,2),
    IN taxaDesl_pc DECIMAL(8,2),
    IN descricao_pc VARCHAR(255),
    IN duracaoEst_pc SMALLINT,
    OUT servicoId INT
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
    
    START TRANSACTION;
    INSERT INTO servico(Nome, Preco, TaxaDeslocamento, Descricao, DuracaoEstimada)
    VALUES(nome_pc, preco_pc, taxaDesl_pc, descricao_pc, duracaoEst_pc);
    
    SET servicoId = LAST_INSERT_ID();
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarAgendamento(
    IN valorPago_pc DECIMAL(8,2),
    IN data_pc DATE,
    IN horario_pc TIME,
	IN cliente_pc INT,
    IN prestador_pc INT,
    IN desloca_pc ENUM('SIM', 'NÃO'),
    IN status_pc ENUM('EM_ANDAMENTO', 'CANCELADO', 'REALIZADO'),
    OUT agendamentoId INT
)
BEGIN

	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
    
    START TRANSACTION;
    INSERT INTO agendamento(Valor_Pago, DataAgendamento, Horario, idCliente, idPrestador, Desloca, StatusAgendamento)
    VALUES(valorPago_pc, data_pc, horario_pc, cliente_pc, prestador_pc, desloca_pc, status_pc);
    
    SET agendamentoID = LAST_INSERT_ID();
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE atualizarCliente(
	IN clienteId_pc INT,
    IN nome_pc VARCHAR(80),
    IN cpf_pc CHAR(11),
    IN email_pc VARCHAR(70),
    IN ddd_pc CHAR(2),
    IN telefone_pc CHAR(9),
    IN cidade_pc VARCHAR(50),
    IN rua_pc VARCHAR(50),
    IN numero_pc VARCHAR(7),
    IN referencia_pc VARCHAR(200)
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;

	START TRANSACTION;
	UPDATE cliente
    SET nome = nome_pc, cpf = cpf_pc, email = email_pc, DDD = ddd_pc, Telefone = telefone_pc, Cidade = cidade_pc, Rua = rua_pc, Numero = numero_pc, Rederencia = referencia_pc
    WHERE idCliente = clienteId_pc;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE atualizarPrestador(
	IN prestadorId_pc INT,
    IN nome_pc VARCHAR(80),
    IN cpf_pc CHAR(11),
    IN email_pc VARCHAR(70),
    IN ddd_pc CHAR(2),
    IN telefone_pc CHAR(9)
)
BEGIN
	
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
    
    START TRANSACTION;
    UPDATE prestador
    SET nome = nome_pc, cpf = cpf_pc, email = email_pc, DDD = ddd_pc, Telefone = telefone_pc
    WHERE idPrestador = prestadorId_pc;
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE atualizarServico(
	IN servicoId INT,
    IN nome_pc VARCHAR(100),
    IN preco_pc DECIMAL(8,2),
    IN taxaDesl_pc DECIMAL(8,2),
    IN descricao_pc VARCHAR(255),
    IN duracaoEst_pc SMALLINT
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
    
    START TRANSACTION;
	UPDATE servico
    SET Nome = nome_pc, Preco = preco_pc, TaxaDeslocamento = taxaDesl_pc, Descricao = descricao_pc, DuracaoEstimada = duracaoEst_pc
	WHERE idServico = servicoId;
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE atualizarAgendamento(
    IN agendamentoId_pc INT,
    IN valorPago_pc DECIMAL(8,2),
    IN data_pc DATE,
    IN horario_pc TIME,
	IN cliente_pc INT,
    IN prestador INT,
    IN desloca_pc ENUM('SIM', 'NÃO'),
    IN status_pc ENUM('EM_ANDAMENTO', 'CANCELADO', 'REALIZADO')
)
BEGIN

	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
    
    START TRANSACTION;
    UPDATE agendamento
    SET ValorPago = valorPago_pc, DataAgendamento = data_pc, Horario = horario_pc, idCliente = cliente_pc, idPrestador = prestador_pc, Desloca = desloca_pc, StatusAgendamento = status_pc
    WHERE idAgendamento = agendamentoId_pc;
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE deletarServico(
	IN servicoId_pc INT
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;

	START TRANSACTION;
	DELETE FROM servico
    WHERE idServico = servicoId_pc;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE deletarAgendamento(
	IN agendamentoId INT
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
	START TRANSACTION;
    
    DELETE FROM agendamento
    WHERE idAgendamento = agendamentoId;
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE deletarCliente(
	IN clienteId INT
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
	START TRANSACTION;
    
    DELETE FROM cliente
    WHERE idCliente = clienteId;
    
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE deletarPrestador(
	IN prestadorId INT
)
BEGIN
	DECLARE EXIT HANDLER FOR SQLEXCEPTION
	BEGIN
		ROLLBACK;
	END;
	START TRANSACTION;
    
    DELETE FROM prestador
    WHERE idPrestador = prestadorId;
    
END $$
DELIMITER ;

-- CRIA O USUARIO (COMENTE A LINHA SE USUARIO JÁ EXISTE)
-- CREATE USER 'systemApplication'@'localhost' IDENTIFIED BY "Pass";
-- CRIA O PAPEL E LIBERA TODAS AS PROCEDURES (COMENTE A CRICÃO DA ROLE SE JÁ EXISTE)
-- CREATE ROLE 'Sistema';
GRANT SELECT ON sistema_agendamento.* TO 'Sistema';
GRANT EXECUTE ON sistema_agendamento.* TO 'Sistema';
GRANT INSERT ON sistema_agendamento.servicosprestadores TO 'Sistema';
GRANT INSERT ON sistema_agendamento.servicosagendados TO 'Sistema';


-- DA O PAPEL AO USUÁRIO E COLOCA COMO PADRÃO AO ENTRAR (SÓ MYSQL8.0 OU SUPERIOR)
GRANT 'Sistema' TO 'systemApplication'@'localhost';
SET DEFAULT ROLE 'Sistema' TO 'systemApplication'@'localhost';


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
