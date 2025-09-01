import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna2
{
	//Elenca id e nome dei prodotti della categoria “Beverages”.
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect("SELECT id,product_name  FROM product WHERE category='Beverages'");
		while(v.hasRow())
		{
			int id = v.readAsInt("id");
			String nome = v.readAsString("product_name");
			System.out.println("ID: "+id+" - Nome: "+nome);
			v.nextRow();
		}
	}
}
