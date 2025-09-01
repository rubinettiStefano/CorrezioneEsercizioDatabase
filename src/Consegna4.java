import database.SqliteDatabase;
import database.VirtualTable;

public class Consegna4
{
	//Elenca nome e quantity_per_unit dei prodotti con confezione che indica “bottles”.
	public static void main(String[] args)
	{
		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect("SELECT product_name,quantity_per_unit as qpu  FROM product WHERE quantity_per_unit LIKE '%bottles%' ");
		while(v.hasRow())
		{

			String nome = v.readAsString("product_name");
			String qpu = v.readAsString("qpu");
			System.out.println("nome "+nome+" - Packaging: "+qpu);
			v.nextRow();
		}
	}
}
