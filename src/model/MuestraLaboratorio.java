package model;

public class MuestraLaboratorio {
    private String codigoMuestra; // Identificador principal
    private String tipoMuestra;   // Ej: Sangre, Orina, Hisopado
    private String paciente;      // Nombre o documento del paciente
    private String estado;        // Pendiente, Analizada, Cancelada

    public MuestraLaboratorio(String codigoMuestra, String tipoMuestra, String paciente, String estado) {
        this.codigoMuestra = codigoMuestra;
        this.tipoMuestra = tipoMuestra;
        this.paciente = paciente;
        this.estado = estado;
    }

    public String getCodigoMuestra() {
        return codigoMuestra;
    }

    public void setCodigoMuestra(String codigoMuestra) {
        this.codigoMuestra = codigoMuestra;
    }

    public String getTipoMuestra() {
        return tipoMuestra;
    }

    public void setTipoMuestra(String tipoMuestra) {
        this.tipoMuestra = tipoMuestra;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Muestra [Código: " + codigoMuestra + "] | Tipo: " + tipoMuestra +
                " | Paciente: " + paciente + " | Estado: " + estado;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MuestraLaboratorio other = (MuestraLaboratorio) obj;
        return this.codigoMuestra.equals(other.codigoMuestra);
    }
}