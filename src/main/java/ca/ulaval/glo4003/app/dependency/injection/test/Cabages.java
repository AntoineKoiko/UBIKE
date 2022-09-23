package ca.ulaval.glo4003.app.dependency.injection.test;

@Component
public class Cabages {
	@Autowire
	private Cunt cunt;
	@Autowire
	private Poubelle poubelle;

	public Cabages(Cunt cunt) {
		this.cunt = cunt;
	}
}
