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
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import java.text.SimpleDateFormat as SimpleDateFormat
import org.openqa.selenium.chrome.ChromeOptions
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import org.openqa.selenium.WebElement as WebElement

// Buat ChromeOptions
ChromeOptions options = new ChromeOptions()
options.addArguments("--incognito")  // mode incognito

// Set ChromeOptions ke RunConfiguration
RunConfiguration.setWebDriverPreferencesProperty("prefs", ["chromeOptions": options])

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://demoqa.com/automation-practice-form')

WebUI.setText(findTestObject('inputFirstName'), FirstName)

WebUI.setText(findTestObject('inputLastName'), LastName)

WebUI.setText(findTestObject('inputUserEmail'), Email)
WebUI.scrollToElement(findTestObject('Object Repository/radiobuttonFemale'), 10)

WebUI.click(findTestObject('radiobuttonFemale'))

WebUI.waitForElementVisible(findTestObject('Object Repository/inputMobileNumber'), 10)

WebUI.setText(findTestObject('inputMobileNumber'), MobileNumber)

String DBO = findTestData('Data Files/formdata').getValue('DOB', 1)

Date parsedDate = new SimpleDateFormat('dd-MM-yyyy').parse(DBO)

String formattedDate = new SimpleDateFormat('dd MMM yyyy', Locale.ENGLISH).format(parsedDate)

// Isi ke form
WebUI.clearText(findTestObject('Object Repository/inputDateofBirth'))

WebUI.setText(findTestObject('Object Repository/inputDateofBirth'), formattedDate)

WebUI.click(findTestObject('Object Repository/inputDateofBirthLabel'))

//WebUI.setText(findTestObject('inputDateofBirth'), DBO)
// klik field Subject
TestObject subjectField = findTestObject('inputSubject')

WebUI.click(subjectField)

// ketik subject
WebUI.sendKeys(subjectField, Subject)

// tunggu dropdown muncul
WebUI.delay(1)

// tekan ENTER untuk memilih
WebUI.sendKeys(subjectField, Keys.chord(Keys.ENTER))

TestObject hobbySportLabel = findTestObject('Object Repository/inputHobiSport')

// scroll ke element (timeout 10 detik)
WebUI.scrollToElement(hobbySportLabel, 10)
WebUI.waitForElementClickable(hobbySportLabel, 10)

// setelah scroll, klik
WebUI.click(hobbySportLabel)

String projectDir = RunConfiguration.getProjectDir()

String filePath = (projectDir + '/Include/resources/') + Picture

// pastikan file ada
File f = new File(filePath)

assert f.exists()

// upload file langsung ke input hidden
WebUI.uploadFile(findTestObject('Object Repository/inputPicture'), filePath)

WebUI.setText(findTestObject('textareaCurrentAddress'), Address)

WebUI.click(findTestObject('selectState'))

WebUI.click(findTestObject('selectvalueState'))

WebUI.click(findTestObject('selectCity'))

WebUI.click(findTestObject('selectvalueCity'))


TestObject submitBtn = findTestObject('btnSubmit')
WebUI.click(submitBtn)


// Klik pakai JS supaya bypass overlay
//WebUI.executeJavaScript("arguments[0].click();", Arrays.asList(el))

// Ambil teks actual dari halaman
boolean isSuccess = WebUI.verifyTextPresent('Thanks for submitting the form', false, FailureHandling.OPTIONAL)

if (ExpectedResult == 'Success') {
	assert isSuccess == true : 'Berhasil Submit'
} else {
	assert isSuccess == false : 'Gagal Submit'
}

