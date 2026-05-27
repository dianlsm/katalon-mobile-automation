import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import pages.LoginPage
import pages.InventoryPage
import pages.CartPage
import pages.CheckoutPage
import pages.CheckoutComplete

// setup
Mobile.startExistingApplication('com.swaglabsmobileapp')

LoginPage.login('standard_user', 'secret_sauce')

// main validation
InventoryPage.addProductToCart()
InventoryPage.openCart()
CartPage.proceedToCheckout()
CheckoutPage.checkout('Dian', 'Lesmana', '2026')
CheckoutComplete.tapFinish()

// tutup app
Mobile.closeApplication()

