package sit707_week1;

public class Main {

	public static void main(String[] args) {

		int choice = 4;

		if (choice == 1) {
			SeleniumOperations.open_chrome_and_close();
		} else if (choice == 2) {
			SeleniumOperations.open_chrome_maximize_close();
		} else if (choice == 3) {
			SeleniumOperations.load_web_page_close();
		} else if (choice == 4) {
			SeleniumOperations.open_chrome_loadpage_resize_close();
		}
	}
}