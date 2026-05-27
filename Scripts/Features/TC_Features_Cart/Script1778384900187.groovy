import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import pages.LoginPage
import pages.InventoryPage
import pages.CartPage


// setup
Mobile.startExistingApplication('com.swaglabsmobileapp')

LoginPage.login('standard_user', 'secret_sauce')

// main validation
InventoryPage.addProductToCart()
InventoryPage.openCart()
CartPage.proceedToCheckout()

// tutup app
Mobile.closeApplication()