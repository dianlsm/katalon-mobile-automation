package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

static void tapFinish() {
	
		Mobile.scrollToText('FINISH')
	
		Mobile.tap(
			findTestObject('Page_Complete/btn_finish'),
			10
		)
	}