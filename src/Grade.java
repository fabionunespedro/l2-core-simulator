public enum Grade {
    D(20),
    C(40),
    B(52),
    A(61),
    S(76);

    private final int nivelMinimo;

    Grade(int nivelMinimo) {
        this.nivelMinimo = nivelMinimo;
    }

    public int getNivelMinimo() {
        return nivelMinimo;
    }

    public static Grade converter(String entrada) {
       for (Grade grade : Grade.values()) {
           if (grade.name().equals(entrada.toUpperCase().trim())) {
               return grade;
           }
       }
        return null;
    }
}
