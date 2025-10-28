package tp6;

public class document {
	protected String titre;
	protected int id;
	protected int nb_pages;
	
	public document() {};
	public document(String t,int id,int nb) {
		this.titre=t;
		this.id=id;
		this.nb_pages=nb;
	};
	
	public void Edition () {
		System.out.println(this.titre+":"+this.getType());
	}
	public String getType() {
		return "document";
	}
	
}
