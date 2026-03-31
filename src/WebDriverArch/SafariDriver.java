package WebDriverArch;

public class SafariDriver implements WebDriver{

	
	public SafariDriver() {
		System.out.println("Launch EdgeDriver Driver");
	}
	
	
	@Override
	public void findElement(String locator) {
		// TODO Auto-generated method stub
		System.out.println("Finding the element using : "+ locator);
	}

	@Override
	public void findElements(String lists) {
		// TODO Auto-generated method stub
		System.out.println("Finding the elements using : "+ lists);
	}

	@Override
	public void get(String url) {
		// TODO Auto-generated method stub
		System.out.println("Enter the URL  : "+ url);
	}

	@Override
	public String getTitle() {
		// TODO Auto-generated method stub
		String title = "Amazon Title";
		return title;
	}

	@Override
	public void click(String element) {
		// TODO Auto-generated method stub
		System.out.println("Click on the element : "+ element);
	}

	@Override
	public void sendKeys(String element, String value) {
		// TODO Auto-generated method stub
		System.out.println("Send keys the value : "+ element + " into " + " value");
	}

	@Override
	public void quit() {
		// TODO Auto-generated method stub
		System.out.println("Close the browser : ");
	}

}
