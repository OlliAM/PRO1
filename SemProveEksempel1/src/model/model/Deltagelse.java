package model.model;

public class Deltagelse {
    private boolean registreret;
    private DeltagerStatus status;
    Studerende studerende;
    Lektion lektion;

    protected Deltagelse(Studerende studerende, Lektion lektion) {
        registreret = false;
        status = DeltagerStatus.TILSTEDE;
        this.studerende = studerende;
        studerende.addDeltagelse(this);
        this.lektion = lektion;
    }

    public boolean erRegistreretFraværende() {
        return registreret && status != DeltagerStatus.TILSTEDE;
    }

    public void setRegistreret(boolean registreret) {
        this.registreret = registreret;
    }

    public void setStatus(DeltagerStatus status) {
        this.status = status;
    }

    public boolean isRegistreret() {
        return registreret;
    }

    public DeltagerStatus getStatus() {
        return status;
    }

    public Studerende getStuderende() {
        return studerende;
    }

    public Lektion getLektion() {
        return lektion;
    }

    @Override
    public String toString() {
        return studerende + " " + registreret + " " + status;
    }
}
