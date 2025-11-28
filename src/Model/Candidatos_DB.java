package Model;

import java.util.ArrayList;

public class Candidatos_DB {
    ArrayList<Candidato> candidatos = new ArrayList<>();

    public ArrayList<Candidato> getCandidatos() {
        return candidatos;
    }

    public class Candidato {
        public int id;
        public String nome;
        public int votos;
        public String imagem;

        public void setVotos(int voto) {
            votos += voto;
        }

        Candidato(int id, String nome, int votos, String imagem) {
            this.id = id;
            this.nome = nome;
            this.votos = votos;
            this.imagem = imagem;
        }

        @Override
        public String toString() {
            return "ID: "+ id+"\nNome: "+ nome+"\nVotos: "+votos+"\nImagem: "+imagem;
        }
    }

    public void criarCandidatos() {
        this.candidatos.add(new Candidato(12, "João", 10,"Image\\candidato.jpg"));
        this.candidatos.add(new Candidato(45, "Maria", 25,"Image\\candidato2.jpg"));
        this.candidatos.add(new Candidato(78, "Pedro", 7,"Image\\candidato3.jpg"));
    }
}
