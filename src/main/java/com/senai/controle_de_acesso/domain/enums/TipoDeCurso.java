package com.senai.controle_de_acesso.domain.enums;

public enum TipoDeCurso {
     CURSO_TECNICO(15,45 ),//tem 45 min
    CURSO_DE_APRENDIZAGEM_INDUSTRIAL(20, 50);//tem 50 min

   private  final int intervaloMinutos;
   private  final  int minutosPorAula;

   TipoDeCurso(int intervalorMinutos, int minutosPorAula){
       this.intervaloMinutos = intervalorMinutos;
       this.minutosPorAula = minutosPorAula;
   }

    public int getIntervaloMinutos() {
        return intervaloMinutos;
    }

    public int getMinutosPorAula() {
        return minutosPorAula;
    }
}
