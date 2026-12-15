package bowling;

public class DernierTour extends Tour {

	protected int quillesAbattuesLancer3;

	public DernierTour() {
		super(10, null);
		this.quillesAbattuesLancer3 = 0;
	}

	@Override
	public void enregistreLancer(int nbQuillesAbattues) {
		
		if (nbQuillesAbattues < 0 || nbQuillesAbattues > 10) {
			throw new IllegalArgumentException("Nombre de quilles invalide : " + nbQuillesAbattues);
		}
        boulesLancees++;
		switch (boulesLancees) {
			case 1:
				quillesAbattuesLancer1 = nbQuillesAbattues;
				break;
			case 2:
				quillesAbattuesLancer2 = nbQuillesAbattues;
				break;
			case 3:
				quillesAbattuesLancer3 = nbQuillesAbattues;
				break;
			default:
				throw new IllegalStateException("pas plus de 3 lancers dans le dernier tour");
		}
	}

	@Override
	public boolean estTermine() {
		if (boulesLancees < 2) {
			return false;
		}
		if (boulesLancees == 3) {
			return true;
		}
		return !estUnStrike() && !estUnSpare();
	}

    @Override
	public int bonusPourStrike() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2;
	}

	@Override
	public int scoreCumule() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesAbattuesLancer3;
	}

	@Override
	public String toString() {
		return super.toString() + ", Troisième lancer: " + quillesAbattuesLancer3;
	}
}