import database.SqliteDatabase;
import database.VirtualTable;

public class EsempioMedia
{

	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect("SELECT AVG(unit_price) as media FROM product");
		double media = v.readAsDouble("media");

		System.out.println("La media del prezzo e "+media);
	}
}

