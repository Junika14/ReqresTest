import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper
import internal.GlobalVariable

assert GlobalVariable.userEmail != null && GlobalVariable.userEmail.trim() != 'GlobalVariable.email kosong. Jalankan TC_GET_Single_User_Ambil_Email dulu.'

def resp = WS.sendRequest(findTestObject('POST_Register_User'))

def body = resp.getResponseText()
if (resp.getStatusCode() == 403 || (body != null && body.contains('Just a moment'))) {
	assert false : 'Cloudflare blocked. Refresh GlobalVariable.cfCookie and rerun.'
}

WS.verifyResponseStatusCode(resp, 201)

def json = new JsonSlurper().parseText(body)
assert json.id != null : "id tidak ada di response"

println("POST Register OK. id=" + json.id)
