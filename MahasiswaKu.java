class Mahasiswa<N, M, C> {
    private N nim;
    private M name;
    private C clas;

    public void setNim(N nim) {
        this.nim = nim;
    }

    public N getNim() {
        return nim;
    }

    public void setName(M name) {
        this.name = name;
    }

    public M getName() {
        return name;
    }

    public void setClas(C clas) {
        this.clas = clas;
    }

    public C getClas() {
        return clas;
    }
}

public class MahasiswaKu {
    public static void main(String[] args) {
        Mahasiswa<String, String, Integer> m = new Mahasiswa<>();

        m.setNim("1102020");
        m.setName("Ferdi");
        m.setClas(21);

        System.out.println(m.getNim());
        System.out.println(m.getName());
        System.out.println(m.getClas());
    }
}