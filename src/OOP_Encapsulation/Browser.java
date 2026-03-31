package OOP_Encapsulation;

public class Browser {
	
	public void launchBrowser() {
		System.out.println("Launching browser...");
		checkBrowserVersion();
		checkOSCompatibility();
		checkBrowserIsUpgraded();
		checkRAMAvailabile();
	}
	
	private void checkBrowserVersion() {
		System.out.println("Check browser Version");
	}
	
	private void checkOSCompatibility() {
		System.out.println("Check os compatibility..");
	}
	
	private void checkBrowserIsUpgraded() {
		System.out.println("check Browser Is Upgraded..");
	}
	
	private void checkRAMAvailabile() {
		System.out.println("check RAMA vailabile..");
	}
	
	

}
