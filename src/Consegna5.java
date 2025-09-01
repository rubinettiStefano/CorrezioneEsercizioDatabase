import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna5
{
	//Elenca nome e prezzo dei prodotti attivi con prezzo non compreso tra 10 e 40.
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect("SELECT product_name as nome,unit_price as prezzo FROM product WHERE unit_price NOT BETWEEN 10 AND 40");
		while(v.hasRow())
		{

			String nome = v.readAsString("nome");
			double prezzo = v.readAsDouble("prezzo");
			System.out.println("Nome: "+nome+ " prezzo: "+prezzo);
			v.nextRow();
		}
	}
}
