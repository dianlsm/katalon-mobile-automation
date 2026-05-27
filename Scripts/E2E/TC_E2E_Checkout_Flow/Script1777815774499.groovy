import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import pages.LoginPage
import pages.InventoryPage

// setup
Mobile.startExistingApplication('com.swaglabsmobileapp')

LoginPage.login('standard_user', 'secret_sauce')

// main validation
InventoryPage.addProductToCart()

// tutup app
Mobile.closeApplication()