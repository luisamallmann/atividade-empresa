/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bean;

import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author luisa
 */
public class Funcionario {

    private String nome;
    private String cargo;
    private float salario;
    private LocalDate datanas;

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the cargo
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * @param cargo the cargo to set
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * @return the salario
     */
    public float getSalario() {
        return salario;
    }

    /**
     * @param salario the salario to set
     */
    public void setSalario(float salario) {
        this.salario = salario;
    }

    /**
     * @return the datanas
     */
    public LocalDate getDatanas() {
        return datanas;
    }

    /**
     * @param datanas the datanas to set
     */
    public void setDatanas(LocalDate datanas) {
        this.datanas = datanas;
    }
    
    public void incluir(Connection conn) throws SQLException{
        String sqlInsert = "INSERT INTO funcionarios(NOME,DATANAS,CARGO,SALARIO) VALUES (?,?,?,?)";
        PreparedStatement stm = null;
        stm = conn.prepareStatement(sqlInsert);
        
        stm.setString(1,getNome());
        stm.setDate(2,java.sql.Date.valueOf(getDatanas()));
        stm.setString(4,getCargo());
        stm.setFloat(5,getSalario());
    }
}
