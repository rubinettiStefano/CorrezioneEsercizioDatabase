import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna6
{
	//Inserisci un nuovo prodotto “Mediterranean Olives” (Condiments, “12 - 250 g jars”, 16.50, stock 50, on_order 0, attivo).
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		String queryInserimento ="INSERT INTO product(product_name,category,quantity_per_unit,unit_price,units_in_stock,units_on_order,discontinued) VALUES "
				+"('Mediterranean Olives','Condiments','12 - 250 g jars',16.50,50,0,0) ";

		db.executeOthers(queryInserimento);
	}
}
