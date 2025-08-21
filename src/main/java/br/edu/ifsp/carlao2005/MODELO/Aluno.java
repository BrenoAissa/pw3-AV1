package br.edu.ifsp.carlao2005.MODELO;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String ra;
    private String email;

    private BigDecimal nota1;
    private BigDecimal nota2;
    private BigDecimal nota3;

    public Aluno() {}

    public Aluno(String nome, String ra, String email, BigDecimal nota1, BigDecimal nota2, BigDecimal nota3) {
        this.nome = nome;
        this.ra = ra;
        this.email = email;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public BigDecimal calcularMedia() {
        return nota1.add(nota2).add(nota3)
                .divide(new BigDecimal(3), 2, BigDecimal.ROUND_HALF_UP);
    }

    public String getStatus() {
        BigDecimal media = calcularMedia();
        if (media.compareTo(new BigDecimal("4")) < 0) {
            return "Reprovado";
        } else if (media.compareTo(new BigDecimal("6")) < 0) {
            return "Recuperação";
        } else {
            return "Aprovado";
        }
    }

    // Getters e setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getNota1() { return nota1; }
    public void setNota1(BigDecimal nota1) { this.nota1 = nota1; }

    public BigDecimal getNota2() { return nota2; }
    public void setNota2(BigDecimal nota2) { this.nota2 = nota2; }

    public BigDecimal getNota3() { return nota3; }
    public void setNota3(BigDecimal nota3) { this.nota3 = nota3; }

    @Override
    public String toString() {
        BigDecimal media = calcularMedia();
        String situacao;

        System.out.println("\nExibindo todos os alunos:");

        if (media.compareTo(BigDecimal.valueOf(6)) >= 0) {
            situacao = "Aprovado";
        } else if (media.compareTo(BigDecimal.valueOf(4)) >= 0) {
            situacao = "Recuperação";
        } else {
            situacao = "Reprovado";
        }

        return "Nome: " + nome + "\n" +
                "Email: " + email + "\n" +
                "RA: " + ra + "\n" +
                "Notas: " + nota1 + " - " + nota2 + " - " + nota3 + "\n" +
                "Média: " + media + "\n" +
                "Situação: " + situacao + "\n";
    }

}
