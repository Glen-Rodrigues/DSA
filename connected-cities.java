import java.util.*;

public class Main
{
    public static void connected_cities(List<String> cities, int map[][], int n)
    {
        for (int i = 0; i < n; i++)
        {
            List<String>sublist = new ArrayList<>();
            for (int j = 0; j < n; j++)
            {
                if (map[i][j] == 1)
                {
                    sublist.add(cities.get(j));
                }
            }
            System.out.println(cities.get(i) + " :connected cities are: " + sublist);
        }
    }
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of cities: ");
		
		int n = sc.nextInt();
		sc.nextLine();
		int map[][] = new int[n][n];
		List<String>cities = new ArrayList<>();
		
		System.out.println("Enter names of cities: ");
		for (int i = 0; i < n; i++)
		{
		    cities.add(sc.nextLine());
		}
    	System.out.println("Enter Matrix data:");
    	for (int i = 0; i < n; i++)
    	{
    	    for (int j = 0; j < n; j++)
    	    {
    	        map[i][j] = sc.nextInt();
    	    }
    	}
    	connected_cities(cities, map, n);
	}
}
