public class Zasobnik {
    private Misto[] zasobnik;
    private int top;
    private int pocatecniKapacita = 12;
    int soucet = 0;
    private double prumernaDelka = 0;
    int pocet = 0;
    public Zasobnik() {
        this.zasobnik = new Misto[pocatecniKapacita];
        this.top = -1;
    }

    public boolean jePrazdny(){
        return top == -1;
    }

    public boolean jePlny(){
        return top == zasobnik.length - 1;
    }

    public void vlozit(Misto misto){
        if(jePlny()){
            System.err.println("Je plny");
        }
        top++;
        zasobnik[top] = misto;
        System.out.println("Misto "+misto.getNazev()+" bylo vlozeno");

    }

    public void vratit(){
        if(jePrazdny()){
            System.err.println("Je prazdny");
        }
        Misto misto = zasobnik[top];
        zasobnik[top] = null;
        top--;
        System.out.println(misto.getNazev()+" bylo odstraneno");
    }

    public void nahled(){
        if(jePrazdny()){
            System.err.println("Je prazdny");
        }
        Misto misto = zasobnik[top];
        System.out.println("Dalsi je: "+misto.getNazev());
    }

    public void zobraz(){
        if(jePrazdny()){
            System.err.println("Je prazdny");
        }
        for (int i = top; i >=0; i--) {
            System.out.println(zasobnik[i].getNazev());
        }
    }
    public void prumernaDelka(){
        if(jePrazdny()){
            System.err.println("Je prazdny");
        }
        for (int i = top; i >=0; i--) {
            soucet = soucet + zasobnik[i].getPobytVeDnech();
            pocet++;
        }
        prumernaDelka = soucet / pocet;
        System.out.println("Prumerna delka pobytu: "+prumernaDelka);
    }

    public String vypisDoSouboru(){
        if(jePrazdny()){
            System.err.println("Je prazdny");
        }
        for (int i = top; i >=0; i--) {
            return zasobnik[i].getNazev()+"; "+zasobnik[i].getKontinent()+"; "+zasobnik[i].getPobytVeDnech();
        }
        return "kokote";
    }
    public boolean maDalsi(){
        if(jePrazdny()){
            System.err.println("Je prazdny");
        }
        for (int i = top; i >=0; i--) {
            return true;
        }
        return false;
    }
}
