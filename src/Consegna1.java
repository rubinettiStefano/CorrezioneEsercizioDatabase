import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna1
{
	//Elenca id e nome di tutti i prodotti attivi (non discontinued).
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect("SELECT id,product_name as pippo FROM product WHERE discontinued=0");
		while(v.hasRow())
		{

			int id = v.readAsInt("id");
			String nome = v.readAsString("pippo");
			System.out.println("ID: "+id+" - Nome: "+nome);
			v.nextRow();
		}
	}
}
