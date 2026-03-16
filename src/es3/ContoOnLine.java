package es3;

public class ContoOnLine extends ContoCorrente {
    private double maxPrelievo;

    public ContoOnLine(String titolare, double saldo, double maxPrelievo) {
        super(titolare, saldo);
        this.maxPrelievo = maxPrelievo;
    }

    @Override
    public void preleva(double importo) throws BancaException {
        // controllo il limite del prelievo online.
        if (importo > maxPrelievo) {
            throw new BancaException("il prelievo non è disponibile");
        }

        super.preleva(importo);
    }

    public void stampaStato() {
        System.out.println("Titolare: " + titolare
                + " | Saldo: " + saldo
                + " | Movimenti: " + nMovimenti
                + " | Max movimenti: " + maxMovimenti
                + " | Max prelievo online: " + maxPrelievo);
    }
}