import database.SqliteDatabase;
import database.VirtualTable;

public class ConsegnaGroupBy
{

//Scrivere prima su SQL poi in Java una query
//che restituisca il prezzo medio
// e la somma delle unita in stock,
// raggruppando per categoria

	public static void main(String[] args)
	{
		String query="SELECT category,AVG(unit_price) as prezzo_medio,SUM(units_in_stock) as totale_unita " +
				"FROM product " +
				"GROUP BY category";

		SqliteDatabase db = new SqliteDatabase("miodatabase.sqlite");

		VirtualTable v = db.executeSelect(query);

		while (v.hasRow())
		{
			System.out.println(v.readAsString("category"));
			System.out.println(v.readAsDouble("prezzo_medio"));
			System.out.println(v.readAsInt("totale_unita"));
			System.out.println();

			v.nextRow();
		}
	}
}
