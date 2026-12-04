-- MySQL Workbench Forward Engineering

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
-- Table `sistema_agendamento`.`Endereco`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Endereco` (
  `idEndereco` INT NOT NULL,
  `Cidade` VARCHAR(45) NOT NULL,
  `Rua` VARCHAR(50) NOT NULL,
  `Numero` VARCHAR(7) NOT NULL,
  `Referencia` VARCHAR(200) NULL,
  PRIMARY KEY (`idEndereco`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Cliente`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Cliente` (
  `idCliente` INT NOT NULL,
  `nome` VARCHAR(80) NOT NULL,
  `cpf` CHAR(11) NULL,
  `email` VARCHAR(70) NULL,
  `endereco` INT NULL,
  PRIMARY KEY (`idCliente`),
  UNIQUE INDEX `cpf_UNIQUE` (`cpf` ASC) VISIBLE,
  INDEX `fk_enderecos_cliente_idx` (`endereco` ASC) VISIBLE,
  CONSTRAINT `fk_enderecos_cliente`
    FOREIGN KEY (`endereco`)
    REFERENCES `sistema_agendamento`.`Endereco` (`idEndereco`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Agendamento`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Agendamento` (
  `idAgendamento` INT NOT NULL,
  `ValorPago` FLOAT NULL,
  `Data` DATE NOT NULL,
  `Horario` TIME NOT NULL,
  `idCliente` INT NOT NULL,
  `Desloca` ENUM('yes', 'no') NOT NULL DEFAULT 'no',
  `Status` ENUM('Em Andamento', 'Cancelado', 'Realizado') NOT NULL DEFAULT 'Em Andamento',
  PRIMARY KEY (`idAgendamento`),
  INDEX `fk_cliente_agendamentos_idx` (`idCliente` ASC) VISIBLE,
  CONSTRAINT `fk_cliente_agendamentos`
    FOREIGN KEY (`idCliente`)
    REFERENCES `sistema_agendamento`.`Cliente` (`idCliente`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Servico`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Servico` (
  `idServico` INT NOT NULL,
  `Nome` VARCHAR(100) NOT NULL,
  `Preco` FLOAT NOT NULL,
  `TaxaDeslocamento` FLOAT NOT NULL,
  `Descricao` VARCHAR(255) NULL,
  `DuracaoEstimada` TINYINT NOT NULL,
  PRIMARY KEY (`idServico`),
  UNIQUE INDEX `Nome_UNIQUE` (`Nome` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`ServicosAgendados`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`ServicosAgendados` (
  `idServico` INT NOT NULL,
  `idAgendamento` INT NOT NULL,
  `ValorServico` FLOAT NOT NULL,
  PRIMARY KEY (`idServico`, `idAgendamento`),
  INDEX `fk_agendameno_servico_idx` (`idAgendamento` ASC) VISIBLE,
  CONSTRAINT `fk_servicos_agendados`
    FOREIGN KEY (`idServico`)
    REFERENCES `sistema_agendamento`.`Servico` (`idServico`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_agendameno_servico`
    FOREIGN KEY (`idAgendamento`)
    REFERENCES `sistema_agendamento`.`Agendamento` (`idAgendamento`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Prestadores`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Prestadores` (
  `idPrestadores` INT NOT NULL,
  `nome` VARCHAR(80) NOT NULL,
  `cpf` CHAR(11) NOT NULL,
  `email` VARCHAR(70) NOT NULL,
  `Disponibilidade` ENUM('sim', 'não') NOT NULL DEFAULT 'não',
  PRIMARY KEY (`idPrestadores`),
  UNIQUE INDEX `cpf_UNIQUE` (`cpf` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`Telefone`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`Telefone` (
  `idTelefone` INT NOT NULL,
  `idCliente` INT NULL,
  `idPrestador` INT NULL,
  `DDD` CHAR(2) NOT NULL,
  `Numero` CHAR(9) NOT NULL,
  PRIMARY KEY (`idTelefone`),
  INDEX `fk_cliente_telefone_idx` (`idCliente` ASC) VISIBLE,
  INDEX `fk_prestador_telefone_idx` (`idPrestador` ASC) VISIBLE,
  CONSTRAINT `fk_cliente_telefone`
    FOREIGN KEY (`idCliente`)
    REFERENCES `sistema_agendamento`.`Cliente` (`idCliente`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_prestador_telefone`
    FOREIGN KEY (`idPrestador`)
    REFERENCES `sistema_agendamento`.`Prestadores` (`idPrestadores`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`ServicosPrestadores`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`ServicosPrestadores` (
  `idServicos` INT NOT NULL,
  `idPrestadores` INT NOT NULL,
  PRIMARY KEY (`idServicos`, `idPrestadores`),
  INDEX `fk_prestadores_servico_idx` (`idPrestadores` ASC) VISIBLE,
  CONSTRAINT `fk_prestadores_servico`
    FOREIGN KEY (`idPrestadores`)
    REFERENCES `sistema_agendamento`.`Prestadores` (`idPrestadores`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_servicos_prestador`
    FOREIGN KEY (`idServicos`)
    REFERENCES `sistema_agendamento`.`Servico` (`idServico`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `sistema_agendamento`.`PrestadoresAgendados`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `sistema_agendamento`.`PrestadoresAgendados` (
  `idAgendamento` INT NOT NULL,
  `idPrestador` INT NOT NULL,
  PRIMARY KEY (`idAgendamento`, `idPrestador`),
  INDEX `fk_prestadores_agendamento_idx` (`idPrestador` ASC) VISIBLE,
  CONSTRAINT `fk_agendamentos_prestador`
    FOREIGN KEY (`idAgendamento`)
    REFERENCES `sistema_agendamento`.`Agendamento` (`idAgendamento`)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
  CONSTRAINT `fk_prestadores_agendamento`
    FOREIGN KEY (`idPrestador`)
    REFERENCES `sistema_agendamento`.`Prestadores` (`idPrestadores`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB;

/*  */
DELIMITER $$
CREATE PROCEDURE cadastrarCliente(
	IN nome_pc VARCHAR(80),
    IN cpf_pc CHAR(11),
    IN email_pc VARCHAR(70)
)
BEGIN
	
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarPrestador(
	IN nome_pc VARCHAR(80),
    IN cpf_pc CHAR(11),
    IN email_pc VARCHAR(70)
)
BEGIN
	
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarEndereco(
	IN cidade_pc VARCHAR(45),
    IN rua_pc VARCHAR(50),
    IN numero_pc VARCHAR(7),
    IN referencia_pc VARCHAR(200)
)
BEGIN
	
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarTelefoneCli(
	IN cliente_pc INT,
    IN ddd_pc CHAR(2),
    IN numero_pc CHAR(9)
)
BEGIN
	
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarTelefonePres(
	IN prestador_pc INT,
    IN ddd_pc CHAR(2),
    IN numero_pc CHAR(9)
)
BEGIN
	
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarServico(
	IN nome_pc VARCHAR(100),
    IN preco_pc FLOAT,
    IN taxaDesl_pc FLOAT,
    IN descricao_pc VARCHAR(255),
    IN duracaoEst_pc TINYINT
)
BEGIN
	
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE cadastrarAgendamento(
	IN valorPago FLOAT
)
BEGIN
	
END $$
DELIMITER ;

CREATE USER "systemAplication"@"localhost" IDENTIFIED BY "Pass";

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
