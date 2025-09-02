package Demo;

public class ExceptionHandling {

	public static void main(String[] args) {
            try {
				demo();
			} catch (Exception e) {
				
				System.out.println(e.getMessage());
				System.out.println(e.getCause());
				e.printStackTrace();
			}
            finally {
            	System.out.println("completed");
			}
    		
		
	}
	public static void demo() throws Exception
	{
		System.out.println("Started");

		int i=1/0;
		
		
	}

}
