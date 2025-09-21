package com.saas.domain;

public class Cedula {
    private String numero;
    private String pais;   

   public Cedula(String numero, String pais) {
    if (numero == null || numero.isEmpty()) {
        throw new IllegalArgumentException("El número de cédula no puede ser nulo o vacío.");
    }

    if (pais == null || pais.isEmpty()) {
        throw new IllegalArgumentException("El país no puede ser nulo o vacío.");
    }

    this.numero = numero;
    this.pais = pais;
    
  }


    

    public String getNumero() {
        return numero;
    }

    public String getPais() {
        return pais;
    }

    @Override
    public String toString() {
        return "Cédula [número=" + numero + ", país=" + pais + "]";
    }


    public boolean equals(Cedula otraCedula) {
        if (otraCedula == null) {
            return false;
        }
        return this.numero.equals(otraCedula.numero) && this.pais.equals(otraCedula.pais);
    }
}
