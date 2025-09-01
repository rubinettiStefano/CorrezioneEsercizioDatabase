import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna7
{
	//Imposta il prezzo di “Chai” a 20
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");
		String queryModifica ="UPDATE product SET unit_price=20 WHERE product_name='Chai'";

		db.executeOthers(queryModifica);
	}
}
