package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

class LoginPage {

    static void login(String username, String password) {
        inputUsername(username)
        inputPassword(password)
        Mobile.hideKeyboard()
        tapLogin()
    }

    static void inputUsername(String username) {
        Mobile.setText(findTestObject('Page_Login/input_username'), username, 10)
    }

    static void inputPassword(String password) {
        Mobile.setText(findTestObject('Page_Login/input_password'), password, 10)
    }

    static void tapLogin() {
        Mobile.tap(findTestObject('Page_Login/btn_login'), 10)
    }

    static void verifyErrorMessage() {
        Mobile.verifyElementVisible(findTestObject('Page_Login/txt_error'), 10)
    }
	static void verifyLockedMessage() {
		Mobile.verifyElementVisible(findTestObject('Page_Login/txt_error_locked'), 10)
	}
}