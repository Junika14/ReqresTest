import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper
import internal.GlobalVariable

def resp = WS.sendRequest(findTestObject('GET_Single_User'))

def body = resp.getResponseText()
if (resp.getStatusCode() == 403 || (body != null && body.contains('Just a moment'))) {
    assert false : 'Cloudflare blocked. Refresh GlobalVariable.cfCookie and rerun.'
}

WS.verifyResponseStatusCode(resp, 200)

def json = new JsonSlurper().parseText(resp.getResponseBodyContent())
def email = json.data.email
GlobalVariable.userEmail = email

