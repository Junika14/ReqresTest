import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

def resp = WS.sendRequest(findTestObject('GET_List_Users'))


def body = resp.getResponseText()
if (resp.getStatusCode() == 403 || (body != null && body.contains('Just a moment'))) {
    assert false : 'Cloudflare blocked. Refresh GlobalVariable.cfCookie and rerun.'
}

WS.verifyResponseStatusCode(resp, 200)
println("GET List Users OK. Status=" + resp.getStatusCode())
