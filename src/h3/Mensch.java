package h3;

public class Mensch {
	public static String name = "Kawhi \"the Klaw\" Leonard";
	public int gebJahr = 1991;
	public int alter = 34;
	
	public void setName(String pName) {
		name = pName;
	}
	public void setGebJahr(int pGebJahr) {
		gebJahr = pGebJahr;
	}
	public void setAlter() {
		alter = 2025 - gebJahr;
	}
	public String getName() {
		return name;
	}
	public int getGebJahr() {
		return gebJahr;
	}
	public int getAlter() {
		return alter;
	}
}
