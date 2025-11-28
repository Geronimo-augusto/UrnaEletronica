package Controller;


import Model.Candidatos_DB;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static View.Urna.*;

public class Voto_DAO {
    private static int num1= -1;
    private static int num2= -1;
    private static int votosNulos=0;
    public static void colocarValor(int num){
        if (num1 == -1){
            num1 = num;
        } else if (num2 == -1) {
            num2 = num;
        }
        teste.setText("");
        ColocarResultado();
    }

    public static void ColocarResultado(){
        System.out.println(Resultado.isVisible());
        if (!Resultado.isVisible()) {
            Resultado.setVisible(true);
        }

        System.out.println("aki");
        if (num2 == -1){
            Resultado.setText("Votando no canditado: "+num1);
            
        }else {
            Resultado.setText("Votando no canditado: "+num1+num2);
        }

    }

    public static void votarBranco(){
        Limpar();
        votosNulos +=1;
    }

    public static void Limpar(){
        num1 =-1;
        num2 =-1;
        Resultado.setText("");
//        Resultado.setVisible(false);
        Imagem.setVisible(false);

    }
    public static void mostrarVotosTotais(ArrayList<Candidatos_DB.Candidato> candidatos){
        String votos = "";
        for(Candidatos_DB.Candidato c : candidatos){
            votos += "\nCandidato: "+ c.nome+ "\n votos: "+c.votos+"\n";
        }
        JOptionPane.showMessageDialog(null,votos);
//        Resultado.setText(votos);
    }

    public static void confirmarVoto(ArrayList<Candidatos_DB.Candidato> candidatos){
        if (!Resultado.isVisible()) {
            Resultado.setVisible(true);
        }

        String idDigitado = num1 + "" + num2;
        Boolean encontrado = false;
        for(Candidatos_DB.Candidato c : candidatos){
            if(idDigitado.equals("" + c.id)){
                Resultado.setText("Votou em: "+c.nome);
                c.setVotos(1);

//                Resultado.setText("O canditado: "+c.nome+"\nTeve: "+c.votos+" de votos");
                encontrado = true;


                Imagem.setVisible(true);
                ImageIcon imageIcon = new ImageIcon(c.imagem);
                java.awt.Image img = imageIcon.getImage().getScaledInstance(243,164, Image.SCALE_SMOOTH);
                Imagem.setIcon(new ImageIcon(img));


                break;
            }
            if(!encontrado){
                Resultado.setText("Canditado não Existente. Voto anulado");
            }
        }

    }

}
