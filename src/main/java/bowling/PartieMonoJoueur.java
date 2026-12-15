package bowling;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {
	private final Tour premierTour; 
    private Tour tourCourant;
	

	public PartieMonoJoueur() {
		tourCourant = new DernierTour();
        for (int numero = 9; numero > 0; numero--) {
		tourCourant = new Tour(numero, tourCourant);
        }
        premierTour = tourCourant;
	}

	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
	if (estTerminee())
            throw new IllegalStateException("La partie est terminée");

        tourCourant.enregistreLancer(nombreDeQuillesAbattues);
        if (tourCourant.estTermine()) {
            tourCourant = tourCourant.getSuivant();
        }
        return ! (this.estTerminee() || tourCourant.getBoulesLancees() == 0);
	}

	
	public int score() {
		return premierTour.scoreCumule();
	}

	
	public boolean estTerminee() {
		return (tourCourant == null);
	}


	
	public int numeroTourCourant() {
		return estTerminee() ? 0 : tourCourant.getNumero();
	}

	
	public int numeroProchainLancer() {
		return estTerminee() ? 0 : tourCourant.getBoulesLancees() + 1;
	}

}
