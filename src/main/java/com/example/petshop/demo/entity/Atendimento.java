package com.example.petshop.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "atendimento")
public class Atendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String data;
    private String diagnostico;
    private String medicamentos;
    private String observacoes;
    private String vacinas;
    private String exames;
    private String veterinario;

    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    public Atendimento() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getMedicamentos() { return medicamentos; }
    public void setMedicamentos(String medicamentos) { this.medicamentos = medicamentos; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getVacinas() { return vacinas; }
    public void setVacinas(String vacinas) { this.vacinas = vacinas; }

    public String getExames() { return exames; }
    public void setExames(String exames) { this.exames = exames; }

    public String getVeterinario() { return veterinario; }
    public void setVeterinario(String veterinario) { this.veterinario = veterinario; }

    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
}