package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

class CheckoutPage {

    static void checkout(String firstname, String lastname, String postalcode) {

        inputFirstname(firstname)
        inputLastname(lastname)
        inputPostalCode(postalcode)

        Mobile.hideKeyboard()

        tapContinue()
    }

    static void inputFirstname(String firstname) {

//        Mobile.waitForElementVisible(
//            findTestObject('Page_Checkout/input_firstName'),
//            10
//        )

        Mobile.setText(
            findTestObject('Page_Checkout/input_firstName'),
            firstname,
            10
        )
    }

    static void inputLastname(String lastname) {

        Mobile.setText(
            findTestObject('Page_Checkout/input_lastName'),
            lastname,
            10
        )
    }

    static void inputPostalCode(String postalcode) {

        Mobile.setText(
            findTestObject('Page_Checkout/input_postalCode'),
            postalcode,
            10
        )
    }

    static void tapContinue() {

        Mobile.tap(
            findTestObject('Page_Checkout/btn_continue'),
            10
        )
    }
}