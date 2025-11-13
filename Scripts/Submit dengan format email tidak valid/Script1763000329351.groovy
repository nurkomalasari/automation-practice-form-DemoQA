import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.chrome.ChromeDriver as ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions as ChromeOptions

WebUI.openBrowser('' // ini tetap wajib
    )

WebUI.navigateToUrl('https://demoqa.com/automation-practice-form')

WebUI.setText(findTestObject('inputFirstName'), FirstName)

WebUI.setText(findTestObject('inputLastName'), LastName)

WebUI.setText(findTestObject('inputUserEmail'), 'nurmala*gmail.com')

WebUI.click(findTestObject('radiobuttonFemale'))

WebUI.setText(findTestObject('inputMobileNumber'), MobileNumber)

WebUI.setText(findTestObject('inputDateofBirth'), DBO)

WebUI.setText(findTestObject('inputSubject'), Subject)

WebUI.sendKeys(findTestObject('Page_Form/inputSubject'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('inputHobiSport'))

// Ambil lokasi file
String projectDir = RunConfiguration.getProjectDir()

String filePath = (projectDir + '/Include/resources/') + Picture

WebUI.uploadFile(findTestObject('Object Repository/input_UploadPicture'), filePath)

WebUI.setText(findTestObject('textareaCurrentAddress'), Address)

WebUI.click(findTestObject('selectState'))

WebUI.click(findTestObject('selectvalueState'))

WebUI.click(findTestObject('selectCity'))

WebUI.click(findTestObject('selectvalueCity'))

WebUI.click(findTestObject('btnSubmit'))

// Ambil teks actual dari halaman
boolean isSuccess = WebUI.verifyTextPresent('Thanks for submitting the form', false, FailureHandling.OPTIONAL)

if (ExpectedResult == 'Success') {
    assert isSuccess == true : 'Gagal: Harusnya berhasil submit tapi tidak muncul pesan sukses.'
} else {
    assert isSuccess == false : 'Gagal: Harusnya gagal tapi malah muncul pesan sukses.'
}

