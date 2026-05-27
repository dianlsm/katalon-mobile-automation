package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

class InventoryPage {

    static void verifyProductPage() {
        Mobile.verifyElementVisible(findTestObject('Page_Inventory/txt_HeaderProducts'), 10)
    }
	
	static void addProductToCart() {
		Mobile.waitForElementPresent(findTestObject('Page_Inventory/btn_addToCart'), 10)
        Mobile.tap(findTestObject('Page_Inventory/btn_addToCart'), 10)
	}
	
	static void atcBikeLight() {
		Mobile.waitForElementPresent(findTestObject('Page_Inventory/atc_bike_light'), 10)
		Mobile.tap(findTestObject('Page_Inventory/atc_bike_light'), 10)
	}
	
	static void atcBikeBolt() {
		Mobile.waitForElementPresent(findTestObject('Page_Inventory/atc_bike_bolt'), 10)
		Mobile.tap(findTestObject('Page_Inventory/atc_bike_light'), 10)
	}
	
	static void openCart() {
		Mobile.verifyElementVisible(findTestObject('Page_Inventory/btn_openCart'), 10)
        Mobile.tap(findTestObject('Page_Inventory/btn_openCart'), 10)
	}
}