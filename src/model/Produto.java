package model;

import java.io.*;
import java.util.*;

/**
 * 
 */
public class Produto {

    /**
     * Default constructor
     */
    public Produto() {
    }

    /**
     * 
     */
    private int id;

    /**
     * 
     */
    private String nome;

    /**
     * 
     */
    private String categoria;

    /**
     * 
     */
    private double preco;

    /**
     * 
     */
    private int quantidade;

    /**
     * 
     */
    private double latitude;

    /**
     * 
     */
    private double longitude;

    /**
     * 
     */
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

   



    /**
     * @param qty 
     * @return
     */
    public void atualizarQuantidade(int qty) {
        // TODO implement here

    }

    /**
     * @param preco 
     * @return
     */
    public void atualizarPreco(double preco) {
        // TODO implement here

    }

    /**
     * @return
     */
    public void ativar() {
        // TODO implement here

    }

    /**
     * @return
     */
    public void desativar() {
        // TODO implement here

    }

}