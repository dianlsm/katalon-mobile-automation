package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

class CartPage {

    static void proceedToCheckout() {
		Mobile.verifyElementVisible(findTestObject('Page_Cart/btn_checkout'), 10)
		Mobile.tap(findTestObject('Page_Cart/btn_checkout'), 10)
    }

}