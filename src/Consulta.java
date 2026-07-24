public class Consulta {
    private int idConsulta;
    private Paciente paciente;
    private String data;
    private String hora;
    private String especialidade;

    public Consulta(int idConsulta, Paciente paciente, String especialidade, String data, String hora) {
        this.idConsulta = idConsulta;
        this.paciente = paciente;
        this.especialidade = especialidade;
        this.data = data;
        this.hora = hora;
    }
    
    public int getIdConsulta(){
        return idConsulta;
    }

    public Paciente getPaciente(){
        return paciente;
    }

    public String getEspecialidade(){
        return especialidade;
    }

    public String getHora(){
        return hora;
    }

    public String getData(){
        return data;
    }
}