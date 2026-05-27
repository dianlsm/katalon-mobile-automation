import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling

import pages.LoginPage
import pages.InventoryPage

// buka app
Mobile.startExistingApplication('com.swaglabsmobileapp', FailureHandling.STOP_ON_FAILURE)


// login
LoginPage.login('standard_user', 'secret_sauce')

// validasi masuk halaman inventory
InventoryPage.verifyProductPage()

// tutup app
Mobile.closeApplication()