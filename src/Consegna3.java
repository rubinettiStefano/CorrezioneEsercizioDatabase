import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna3
{
	//Elenca nome e prezzo dei prodotti “Seafood” con prezzo < 20.
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect("SELECT product_name,unit_price FROM product WHERE category='Seafood' and unit_price<20");
		while(v.hasRow())
		{

			String nome = v.readAsString("product_name");
			double prezzo = v.readAsDouble("unit_price");
			System.out.println("prezzo: "+prezzo+" - Nome: "+nome);
			v.nextRow();
		}
	}
}
