import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna8
{
	//Cancella i prodotti discontinued con stock = 0.
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");
		String query = "DELETE FROM product WHERE discontinued=1 AND units_in_stock=0";
		db.executeOthers(query);
	}
}
