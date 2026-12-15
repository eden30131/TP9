package bowling;

public class Tour {

	public int numero;
	public int boulesLancees;
	protected int quillesAbattuesLancer1;
	protected int quillesAbattuesLancer2;
	private Tour suivant;

    public Tour(){}

	public Tour(int numero, Tour suivant) {
        if (numero < 1 || numero > 10) {
            throw new IllegalArgumentException("Numéro de tour invalide : " + numero);
        }
        
		this.numero = numero;
		this.suivant = suivant;
		this.boulesLancees = 0;
		this.quillesAbattuesLancer1 = 0;
		this.quillesAbattuesLancer2 = 0;
	}

	public Tour getSuivant() {
		return suivant;
	}
    public int getBoulesLancees() {
        return boulesLancees;
    }
    public  int getNumero() {
        return numero;
    }

	public void enregistreLancer(int nbQuillesAbattues) {
		if (estTermine()) {
			throw new IllegalStateException("Ce tour est déjà terminé");
		}
		if (nbQuillesAbattues < 0 || nbQuillesAbattues > 10) {
			throw new IllegalArgumentException("Nb de quilles invalide : " + nbQuillesAbattues);
		}
        if (boulesLancees > 1){
            throw new IllegalStateException("Max 2 lancés par tour");
        }

		if (boulesLancees == 0) {
			quillesAbattuesLancer1 = nbQuillesAbattues;
			boulesLancees = 1;
		} else {
			if (quillesAbattuesLancer1 + nbQuillesAbattues > 10) {
				throw new IllegalArgumentException("Impossible d'abattre plus de 10 quilles en un tour");
			}
			quillesAbattuesLancer2 = nbQuillesAbattues;
			boulesLancees = 2;
		}

	}

	
	public boolean estTermine() {
		return estUnStrike() || boulesLancees == 2;
	}

	
	public boolean estUnStrike() {
		return boulesLancees >= 1 && quillesAbattuesLancer1 == 10;
	}

	
	public boolean estUnSpare() {
		return boulesLancees >= 2 && !estUnStrike()
				&& (quillesAbattuesLancer1 + quillesAbattuesLancer2 == 10);
	}

	
	public int bonusPourStrike() {
		if (estUnStrike()) {
			return quillesAbattuesLancer1 + suivant.bonusPourSpare();
		} else {
			return quillesAbattuesLancer1 + quillesAbattuesLancer2;
		}
	}

	public int bonusPourSpare() {
		return quillesAbattuesLancer1;
	}

	public int scoreCumule() {
		int scoreTour;
		if (estUnStrike()) {
			scoreTour = 10 + suivant.bonusPourStrike();
		} else if (estUnSpare()) {
			scoreTour = 10 + suivant.bonusPourSpare();
		} else {
			scoreTour = quillesAbattuesLancer1 + quillesAbattuesLancer2;
		}

		if (suivant != null) {
			return scoreTour + suivant.scoreCumule();
		}
		return scoreTour + suivant.scoreCumule();
	}

	@Override
	public String toString() {
		return "Tour " + numero + " [" + quillesAbattuesLancer1 + ", " + quillesAbattuesLancer2 + "]";
	}
}