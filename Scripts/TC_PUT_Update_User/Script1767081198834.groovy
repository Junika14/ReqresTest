import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper

def resp = WS.sendRequest(findTestObject('PUT_Update_User'))

def body = resp.getResponseText()
if (resp.getStatusCode() == 403 || (body != null && body.contains('Just a moment'))) {
    assert false : 'Cloudflare blocked. Refresh GlobalVariable.cfCookie and rerun.'
}

WS.verifyResponseStatusCode(resp, 200)

// Optional verify field "updatedAt" ada
def json = new JsonSlurper().parseText(body)
assert json.updatedAt != null : "updatedAt tidak ada di response"

println("PUT Update OK. updatedAt=" + json.updatedAt)
