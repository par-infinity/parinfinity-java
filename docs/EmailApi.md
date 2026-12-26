# EmailApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**sendEmail**](EmailApi.md#sendEmail) | **POST** /mail/send/ | Send an email |
| [**sendEmailWithHttpInfo**](EmailApi.md#sendEmailWithHttpInfo) | **POST** /mail/send/ | Send an email |



## sendEmail

> SendEmailResponse sendEmail(sendEmailRequest)

Send an email

Send one email from a mailbox of your account. The API key needs the **mail** scope, and your main KYC must be completed.  - &#x60;from&#x60; is a mailbox saved under **Mail → Settings**. - Up to 20 recipients in total (&#x60;to&#x60;, &#x60;cc&#x60; and &#x60;bcc&#x60;), and 200 emails per account per day (UTC). - Addresses that opted out of your emails are left out. If every &#x60;to&#x60; address opted out, nothing is sent. - Attachments: up to 10 files, 20 MB together. Give a Media Center ID, or an &#x60;https://&#x60; link on a public   address and the standard port. Redirects are not followed. - &#x60;server_id&#x60; is the ID of the email in your mail logs. \&quot;Email Sent\&quot; means the mail server accepted the email,   not that it was delivered. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.SendEmailRequest;
import com.parinfinity.model.SendEmailResponse;
import java.util.*;
import com.parinfinity.api.EmailApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        EmailApi apiInstance = new EmailApi(defaultClient);
        SendEmailRequest sendEmailRequest = new SendEmailRequest(); // SendEmailRequest | 
        try {
            SendEmailResponse result = apiInstance.sendEmail(sendEmailRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling EmailApi#sendEmail");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sendEmailRequest** | [**SendEmailRequest**](SendEmailRequest.md)|  | |

### Return type

[**SendEmailResponse**](SendEmailResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Accepted by the mail server |  -  |
| **400** | The request is not valid; &#x60;reason&#x60; names the field |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |

## sendEmailWithHttpInfo

> ApiResponse<SendEmailResponse> sendEmailWithHttpInfo(sendEmailRequest)

Send an email

Send one email from a mailbox of your account. The API key needs the **mail** scope, and your main KYC must be completed.  - &#x60;from&#x60; is a mailbox saved under **Mail → Settings**. - Up to 20 recipients in total (&#x60;to&#x60;, &#x60;cc&#x60; and &#x60;bcc&#x60;), and 200 emails per account per day (UTC). - Addresses that opted out of your emails are left out. If every &#x60;to&#x60; address opted out, nothing is sent. - Attachments: up to 10 files, 20 MB together. Give a Media Center ID, or an &#x60;https://&#x60; link on a public   address and the standard port. Redirects are not followed. - &#x60;server_id&#x60; is the ID of the email in your mail logs. \&quot;Email Sent\&quot; means the mail server accepted the email,   not that it was delivered. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.SendEmailRequest;
import com.parinfinity.model.SendEmailResponse;
import java.util.*;
import com.parinfinity.api.EmailApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        EmailApi apiInstance = new EmailApi(defaultClient);
        SendEmailRequest sendEmailRequest = new SendEmailRequest(); // SendEmailRequest | 
        try {
            ApiResponse<SendEmailResponse> response = apiInstance.sendEmailWithHttpInfo(sendEmailRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling EmailApi#sendEmail");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sendEmailRequest** | [**SendEmailRequest**](SendEmailRequest.md)|  | |

### Return type

ApiResponse<[**SendEmailResponse**](SendEmailResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Accepted by the mail server |  -  |
| **400** | The request is not valid; &#x60;reason&#x60; names the field |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |

