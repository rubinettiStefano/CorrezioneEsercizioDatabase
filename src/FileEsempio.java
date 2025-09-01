import database.SqliteDatabase;
import database.VirtualTable;

public class FileEsempio
{
	// 1,3,9,16,18,36,41,44
	public static void main(String[] args)
	{
		//Collegamento
		SqliteDatabase db = new SqliteDatabase("db.sqlite");

		//LETTURA
		VirtualTable v = db.executeSelect("SELECT * FROM libro");
		while(v.hasRow())
		{
			String t 	=v.readAsString("titolo");
			String a 	=v.readAsString("autore");
			int p 		=v.readAsInt("pagine");
			System.out.println(t+a+p);
			v.nextRow();
		}

		//FINE LETTURA
		//Scrittura
//		db.executeOthers("INSERT INTO libro (autore,titolo,pagine) values ('Terzo libro bello','non io',95)");

	}
}
