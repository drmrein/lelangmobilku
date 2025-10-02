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

// set up preparation open browser
WebUI.openBrowser('')

WebUI.maximizeWindow()

// access to url apps
WebUI.navigateToUrl((((('https://' + GlobalVariable.usernameWeb) + ':') + GlobalVariable.passWeb) + '@') + GlobalVariable.URL)

WebUI.verifyElementText(findTestObject('register/lbl_selamatDatang'), 'Selamat Datang')

WebUI.takeScreenshot()

// step for registration
WebUI.click(findTestObject('register/btn_daftarSekarang'))

WebUI.delay(1)

WebUI.verifyElementText(findTestObject('register/lbl_formPendaftaran'), 'Form Pendaftaran')

WebUI.takeScreenshot()

// step for input mandatory field
WebUI.setText(findTestObject('register/inp_namaDepan'), 'Darma')

WebUI.setText(findTestObject('register/inp_namaBelakang'), 'Rein')

WebUI.setText(findTestObject('register/inp_tempatLahir'), 'Medan')

// pick date picker of DOB
WebUI.click(findTestObject('register/inp_tanggalLahir'))

WebUI.click(findTestObject('register/inp_dropdownYears'))

WebUI.click(findTestObject('register/inp_years'))

WebUI.click(findTestObject('register/inp_dropdownMonth'))

WebUI.click(findTestObject('register/inp_month'))

WebUI.click(findTestObject('register/inp_date'))

WebUI.click(findTestObject('register/btn_selectDate'))

// generate 16 digit random number for KTP
String randomNumber = ''

for (int i = 0; i < 16; i++) {
    randomNumber += ((Math.random() * 10) as int)
}

println('Random 16 digit number: ' + randomNumber)

WebUI.setText(findTestObject('register/inp_ktp'), randomNumber)

// step for upload KTP
String projectDir = RunConfiguration.getProjectDir()

String filePath = projectDir + '/UploadFile/KTP.JPG'

WebUI.uploadFile(findTestObject('register/btn_uploadFile'), filePath)

WebUI.delay(1)

// step for input provinsi
WebUI.click(findTestObject('register/inp_checkboxKTP'))

WebUI.setText(findTestObject('register/inp_provinsi'), 'DKI')

WebUI.delay(1)

WebUI.verifyTextPresent('DKI Jakarta', false)

WebUI.click(findTestObject('register/inp_provinsiValue'))

// step for input kota
WebUI.setText(findTestObject('register/inp_kota'), 'Selatan')

WebUI.delay(1)

WebUI.verifyTextPresent('Kota Jakarta Selatan', false)

WebUI.click(findTestObject('register/inp_kotaValue'))

WebUI.setText(findTestObject('register/inp_alamatDomisili'), 'Jalan Street')

// generate random phone no
String randomPhoneNumber = ''

for (int i = 0; i < 10; i++) {
    randomPhoneNumber += ((Math.random() * 10) as int)
}

println('Random phone no: ' + randomPhoneNumber)

WebUI.setText(findTestObject('register/inp_nomorTelepon'), randomPhoneNumber)

// step for input mandatory field
WebUI.scrollToElement(findTestObject('register/inp_pilihPekerjaan'), 0)

WebUI.click(findTestObject('register/inp_pilihPekerjaan'))

WebUI.click(findTestObject('register/inp_pilihPekerjaanValue'))

WebUI.setText(findTestObject('register/inp_namaPerusahaan'), 'PT Suksesi')

WebUI.setText(findTestObject('register/inp_alamatPerusahaan'), 'Jalan Street 2')

WebUI.setText(findTestObject('register/inp_nomorTelpPerusahaan'), GlobalVariable.phone)

WebUI.click(findTestObject('register/inp_jenisKendaraan'))

WebUI.click(findTestObject('register/inp_jenisKendaraanValue'))

WebUI.click(findTestObject('register/inp_kendaraanYangDicari'))

WebUI.click(findTestObject('register/inp_kendaraanyangDicariValue'))

WebUI.click(findTestObject('register/inp_tujuanPembelian'))

WebUI.click(findTestObject('register/inp_tujuanPembelianValue'))

// generate random email for reusable new register
String email = ('test' + System.currentTimeMillis()) + '@gmail.com'

println(email)

WebUI.setText(findTestObject('register/inp_email'), email)

WebUI.setText(findTestObject('register/inp_pass'), GlobalVariable.pass)

WebUI.setText(findTestObject('register/inp_passConfirm'), GlobalVariable.pass)

WebUI.takeScreenshot()

WebUI.click(findTestObject('register/btn_selanjutnya'))

WebUI.delay(1)

WebUI.takeScreenshot()

return email

