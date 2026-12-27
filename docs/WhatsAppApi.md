# WhatsAppApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**sendWhatsappMessage**](WhatsAppApi.md#sendWhatsappMessage) | **POST** /whatsapp/send/ | Send a WhatsApp message |
| [**sendWhatsappMessageWithHttpInfo**](WhatsAppApi.md#sendWhatsappMessageWithHttpInfo) | **POST** /whatsapp/send/ | Send a WhatsApp message |
| [**whatsappBusiness**](WhatsAppApi.md#whatsappBusiness) | **GET** /whatsapp/business/{business_id}/ | Get a WhatsApp business |
| [**whatsappBusinessWithHttpInfo**](WhatsAppApi.md#whatsappBusinessWithHttpInfo) | **GET** /whatsapp/business/{business_id}/ | Get a WhatsApp business |
| [**whatsappBusinesses**](WhatsAppApi.md#whatsappBusinesses) | **GET** /whatsapp/business/ | List WhatsApp businesses |
| [**whatsappBusinessesWithHttpInfo**](WhatsAppApi.md#whatsappBusinessesWithHttpInfo) | **GET** /whatsapp/business/ | List WhatsApp businesses |
| [**whatsappInteractive**](WhatsAppApi.md#whatsappInteractive) | **GET** /whatsapp/interactive/{interactive_id}/ | Get an interactive message |
| [**whatsappInteractiveWithHttpInfo**](WhatsAppApi.md#whatsappInteractiveWithHttpInfo) | **GET** /whatsapp/interactive/{interactive_id}/ | Get an interactive message |
| [**whatsappInteractives**](WhatsAppApi.md#whatsappInteractives) | **GET** /whatsapp/interactives/ | List interactive messages |
| [**whatsappInteractivesWithHttpInfo**](WhatsAppApi.md#whatsappInteractivesWithHttpInfo) | **GET** /whatsapp/interactives/ | List interactive messages |
| [**whatsappMessageStatus**](WhatsAppApi.md#whatsappMessageStatus) | **GET** /whatsapp/status/ | Get the status of a WhatsApp message |
| [**whatsappMessageStatusWithHttpInfo**](WhatsAppApi.md#whatsappMessageStatusWithHttpInfo) | **GET** /whatsapp/status/ | Get the status of a WhatsApp message |
| [**whatsappNumber**](WhatsAppApi.md#whatsappNumber) | **GET** /whatsapp/number/{number_id}/ | Get a WhatsApp number |
| [**whatsappNumberWithHttpInfo**](WhatsAppApi.md#whatsappNumberWithHttpInfo) | **GET** /whatsapp/number/{number_id}/ | Get a WhatsApp number |
| [**whatsappNumbers**](WhatsAppApi.md#whatsappNumbers) | **GET** /whatsapp/numbers/ | List WhatsApp numbers |
| [**whatsappNumbersWithHttpInfo**](WhatsAppApi.md#whatsappNumbersWithHttpInfo) | **GET** /whatsapp/numbers/ | List WhatsApp numbers |
| [**whatsappTemplate**](WhatsAppApi.md#whatsappTemplate) | **GET** /whatsapp/template/{template_id}/ | Get a WhatsApp template |
| [**whatsappTemplateWithHttpInfo**](WhatsAppApi.md#whatsappTemplateWithHttpInfo) | **GET** /whatsapp/template/{template_id}/ | Get a WhatsApp template |
| [**whatsappTemplates**](WhatsAppApi.md#whatsappTemplates) | **GET** /whatsapp/templates/ | List WhatsApp templates |
| [**whatsappTemplatesWithHttpInfo**](WhatsAppApi.md#whatsappTemplatesWithHttpInfo) | **GET** /whatsapp/templates/ | List WhatsApp templates |



## sendWhatsappMessage

> SendWhatsappMessageResponse sendWhatsappMessage(sendWhatsappMessageRequest)

Send a WhatsApp message

Send one WhatsApp message from one of your WhatsApp numbers. The API key needs the **whatsapp** scope, and your main KYC must be completed.  What to send depends on &#x60;message_type&#x60;:  - &#x60;text&#x60;: &#x60;message&#x60;, and optionally &#x60;preview_url&#x60;. - &#x60;location&#x60;: &#x60;longitude&#x60; and &#x60;latitude&#x60;, and optionally &#x60;location_name&#x60; and &#x60;location_address&#x60;. - &#x60;image&#x60;, &#x60;video&#x60;, &#x60;document&#x60;, &#x60;audio&#x60;, &#x60;sticker&#x60;: &#x60;media_id&#x60; or &#x60;link&#x60;, and for a document optionally &#x60;filename&#x60;. - &#x60;template&#x60;: &#x60;template_id&#x60;, and what the template needs: &#x60;header_variable&#x60; (text header with a variable), &#x60;media_id&#x60; or &#x60;link&#x60; (image, video or document header) and optionally &#x60;filename&#x60; (document), &#x60;longitude&#x60; and &#x60;latitude&#x60; and optionally &#x60;location_name&#x60; and &#x60;location_address&#x60; (location header), &#x60;body_variables&#x60;, &#x60;url_variable&#x60; (button link with a variable). - &#x60;interactive&#x60;: &#x60;interactive_id&#x60;.  The answer is &#x60;200&#x60; also when WhatsApp refused the message: check &#x60;status&#x60; (&#x60;sent&#x60; or &#x60;failed&#x60;). A number that opted out of your WhatsApp messages, a country blocked in your WhatsApp rates, an account without active WhatsApp and a reached spending limit answer &#x60;403&#x60;. An unknown &#x60;from&#x60; number answers &#x60;405&#x60;. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        SendWhatsappMessageRequest sendWhatsappMessageRequest = new SendWhatsappMessageRequest(); // SendWhatsappMessageRequest | 
        try {
            SendWhatsappMessageResponse result = apiInstance.sendWhatsappMessage(sendWhatsappMessageRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#sendWhatsappMessage");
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
| **sendWhatsappMessageRequest** | [**SendWhatsappMessageRequest**](SendWhatsappMessageRequest.md)|  | |

### Return type

[**SendWhatsappMessageResponse**](SendWhatsappMessageResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## sendWhatsappMessageWithHttpInfo

> ApiResponse<SendWhatsappMessageResponse> sendWhatsappMessageWithHttpInfo(sendWhatsappMessageRequest)

Send a WhatsApp message

Send one WhatsApp message from one of your WhatsApp numbers. The API key needs the **whatsapp** scope, and your main KYC must be completed.  What to send depends on &#x60;message_type&#x60;:  - &#x60;text&#x60;: &#x60;message&#x60;, and optionally &#x60;preview_url&#x60;. - &#x60;location&#x60;: &#x60;longitude&#x60; and &#x60;latitude&#x60;, and optionally &#x60;location_name&#x60; and &#x60;location_address&#x60;. - &#x60;image&#x60;, &#x60;video&#x60;, &#x60;document&#x60;, &#x60;audio&#x60;, &#x60;sticker&#x60;: &#x60;media_id&#x60; or &#x60;link&#x60;, and for a document optionally &#x60;filename&#x60;. - &#x60;template&#x60;: &#x60;template_id&#x60;, and what the template needs: &#x60;header_variable&#x60; (text header with a variable), &#x60;media_id&#x60; or &#x60;link&#x60; (image, video or document header) and optionally &#x60;filename&#x60; (document), &#x60;longitude&#x60; and &#x60;latitude&#x60; and optionally &#x60;location_name&#x60; and &#x60;location_address&#x60; (location header), &#x60;body_variables&#x60;, &#x60;url_variable&#x60; (button link with a variable). - &#x60;interactive&#x60;: &#x60;interactive_id&#x60;.  The answer is &#x60;200&#x60; also when WhatsApp refused the message: check &#x60;status&#x60; (&#x60;sent&#x60; or &#x60;failed&#x60;). A number that opted out of your WhatsApp messages, a country blocked in your WhatsApp rates, an account without active WhatsApp and a reached spending limit answer &#x60;403&#x60;. An unknown &#x60;from&#x60; number answers &#x60;405&#x60;. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        SendWhatsappMessageRequest sendWhatsappMessageRequest = new SendWhatsappMessageRequest(); // SendWhatsappMessageRequest | 
        try {
            ApiResponse<SendWhatsappMessageResponse> response = apiInstance.sendWhatsappMessageWithHttpInfo(sendWhatsappMessageRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#sendWhatsappMessage");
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
| **sendWhatsappMessageRequest** | [**SendWhatsappMessageRequest**](SendWhatsappMessageRequest.md)|  | |

### Return type

ApiResponse<[**SendWhatsappMessageResponse**](SendWhatsappMessageResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappBusiness

> ListWhatsappBusinessesResponse whatsappBusiness(businessId)

Get a WhatsApp business

Returns one WhatsApp Business account, as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String businessId = "businessId_example"; // String | `business_id` from **List WhatsApp businesses**
        try {
            ListWhatsappBusinessesResponse result = apiInstance.whatsappBusiness(businessId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappBusiness");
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
| **businessId** | **String**| &#x60;business_id&#x60; from **List WhatsApp businesses** | |

### Return type

[**ListWhatsappBusinessesResponse**](ListWhatsappBusinessesResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappBusinessWithHttpInfo

> ApiResponse<ListWhatsappBusinessesResponse> whatsappBusinessWithHttpInfo(businessId)

Get a WhatsApp business

Returns one WhatsApp Business account, as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String businessId = "businessId_example"; // String | `business_id` from **List WhatsApp businesses**
        try {
            ApiResponse<ListWhatsappBusinessesResponse> response = apiInstance.whatsappBusinessWithHttpInfo(businessId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappBusiness");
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
| **businessId** | **String**| &#x60;business_id&#x60; from **List WhatsApp businesses** | |

### Return type

ApiResponse<[**ListWhatsappBusinessesResponse**](ListWhatsappBusinessesResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappBusinesses

> ListWhatsappBusinessesResponse whatsappBusinesses()

List WhatsApp businesses

Returns your WhatsApp Business accounts. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ListWhatsappBusinessesResponse result = apiInstance.whatsappBusinesses();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappBusinesses");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**ListWhatsappBusinessesResponse**](ListWhatsappBusinessesResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappBusinessesWithHttpInfo

> ApiResponse<ListWhatsappBusinessesResponse> whatsappBusinessesWithHttpInfo()

List WhatsApp businesses

Returns your WhatsApp Business accounts. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ApiResponse<ListWhatsappBusinessesResponse> response = apiInstance.whatsappBusinessesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappBusinesses");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**ListWhatsappBusinessesResponse**](ListWhatsappBusinessesResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappInteractive

> GetWhatsappInteractiveResponse whatsappInteractive(interactiveId)

Get an interactive message

Returns one interactive message with its content (&#x60;interactive&#x60;), as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String interactiveId = "interactiveId_example"; // String | `interactive_id` from **List interactive messages**
        try {
            GetWhatsappInteractiveResponse result = apiInstance.whatsappInteractive(interactiveId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappInteractive");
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
| **interactiveId** | **String**| &#x60;interactive_id&#x60; from **List interactive messages** | |

### Return type

[**GetWhatsappInteractiveResponse**](GetWhatsappInteractiveResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappInteractiveWithHttpInfo

> ApiResponse<GetWhatsappInteractiveResponse> whatsappInteractiveWithHttpInfo(interactiveId)

Get an interactive message

Returns one interactive message with its content (&#x60;interactive&#x60;), as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String interactiveId = "interactiveId_example"; // String | `interactive_id` from **List interactive messages**
        try {
            ApiResponse<GetWhatsappInteractiveResponse> response = apiInstance.whatsappInteractiveWithHttpInfo(interactiveId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappInteractive");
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
| **interactiveId** | **String**| &#x60;interactive_id&#x60; from **List interactive messages** | |

### Return type

ApiResponse<[**GetWhatsappInteractiveResponse**](GetWhatsappInteractiveResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappInteractives

> ListWhatsappInteractivesResponse whatsappInteractives()

List interactive messages

Returns your saved interactive messages, without their content. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ListWhatsappInteractivesResponse result = apiInstance.whatsappInteractives();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappInteractives");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**ListWhatsappInteractivesResponse**](ListWhatsappInteractivesResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappInteractivesWithHttpInfo

> ApiResponse<ListWhatsappInteractivesResponse> whatsappInteractivesWithHttpInfo()

List interactive messages

Returns your saved interactive messages, without their content. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ApiResponse<ListWhatsappInteractivesResponse> response = apiInstance.whatsappInteractivesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappInteractives");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**ListWhatsappInteractivesResponse**](ListWhatsappInteractivesResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappMessageStatus

> GetWhatsappMessageStatusResponse whatsappMessageStatus(messageId)

Get the status of a WhatsApp message

Returns one message, as a list with one entry. The API key needs the **whatsapp** or the **sms** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String messageId = "0b7f2c3e-6a41-4c2d-9d55-2f1e8a7b9c10"; // String | `id` or `wa_id` from **Send a WhatsApp message**
        try {
            GetWhatsappMessageStatusResponse result = apiInstance.whatsappMessageStatus(messageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappMessageStatus");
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
| **messageId** | **String**| &#x60;id&#x60; or &#x60;wa_id&#x60; from **Send a WhatsApp message** | |

### Return type

[**GetWhatsappMessageStatusResponse**](GetWhatsappMessageStatusResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappMessageStatusWithHttpInfo

> ApiResponse<GetWhatsappMessageStatusResponse> whatsappMessageStatusWithHttpInfo(messageId)

Get the status of a WhatsApp message

Returns one message, as a list with one entry. The API key needs the **whatsapp** or the **sms** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String messageId = "0b7f2c3e-6a41-4c2d-9d55-2f1e8a7b9c10"; // String | `id` or `wa_id` from **Send a WhatsApp message**
        try {
            ApiResponse<GetWhatsappMessageStatusResponse> response = apiInstance.whatsappMessageStatusWithHttpInfo(messageId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappMessageStatus");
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
| **messageId** | **String**| &#x60;id&#x60; or &#x60;wa_id&#x60; from **Send a WhatsApp message** | |

### Return type

ApiResponse<[**GetWhatsappMessageStatusResponse**](GetWhatsappMessageStatusResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappNumber

> ListWhatsappNumbersResponse whatsappNumber(numberId)

Get a WhatsApp number

Returns one WhatsApp number, as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String numberId = "numberId_example"; // String | `phone_number_id` from **List WhatsApp numbers**
        try {
            ListWhatsappNumbersResponse result = apiInstance.whatsappNumber(numberId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappNumber");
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
| **numberId** | **String**| &#x60;phone_number_id&#x60; from **List WhatsApp numbers** | |

### Return type

[**ListWhatsappNumbersResponse**](ListWhatsappNumbersResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappNumberWithHttpInfo

> ApiResponse<ListWhatsappNumbersResponse> whatsappNumberWithHttpInfo(numberId)

Get a WhatsApp number

Returns one WhatsApp number, as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String numberId = "numberId_example"; // String | `phone_number_id` from **List WhatsApp numbers**
        try {
            ApiResponse<ListWhatsappNumbersResponse> response = apiInstance.whatsappNumberWithHttpInfo(numberId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappNumber");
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
| **numberId** | **String**| &#x60;phone_number_id&#x60; from **List WhatsApp numbers** | |

### Return type

ApiResponse<[**ListWhatsappNumbersResponse**](ListWhatsappNumbersResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappNumbers

> ListWhatsappNumbersResponse whatsappNumbers()

List WhatsApp numbers

Returns your WhatsApp numbers. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ListWhatsappNumbersResponse result = apiInstance.whatsappNumbers();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappNumbers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**ListWhatsappNumbersResponse**](ListWhatsappNumbersResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappNumbersWithHttpInfo

> ApiResponse<ListWhatsappNumbersResponse> whatsappNumbersWithHttpInfo()

List WhatsApp numbers

Returns your WhatsApp numbers. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ApiResponse<ListWhatsappNumbersResponse> response = apiInstance.whatsappNumbersWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappNumbers");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**ListWhatsappNumbersResponse**](ListWhatsappNumbersResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappTemplate

> GetWhatsappTemplateResponse whatsappTemplate(templateId)

Get a WhatsApp template

Returns one template with its content (&#x60;components&#x60;), as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String templateId = "templateId_example"; // String | `template_id` from **List WhatsApp templates**
        try {
            GetWhatsappTemplateResponse result = apiInstance.whatsappTemplate(templateId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappTemplate");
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
| **templateId** | **String**| &#x60;template_id&#x60; from **List WhatsApp templates** | |

### Return type

[**GetWhatsappTemplateResponse**](GetWhatsappTemplateResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappTemplateWithHttpInfo

> ApiResponse<GetWhatsappTemplateResponse> whatsappTemplateWithHttpInfo(templateId)

Get a WhatsApp template

Returns one template with its content (&#x60;components&#x60;), as a list with one entry. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; list. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        String templateId = "templateId_example"; // String | `template_id` from **List WhatsApp templates**
        try {
            ApiResponse<GetWhatsappTemplateResponse> response = apiInstance.whatsappTemplateWithHttpInfo(templateId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappTemplate");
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
| **templateId** | **String**| &#x60;template_id&#x60; from **List WhatsApp templates** | |

### Return type

ApiResponse<[**GetWhatsappTemplateResponse**](GetWhatsappTemplateResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## whatsappTemplates

> ListWhatsappTemplatesResponse whatsappTemplates()

List WhatsApp templates

Returns your WhatsApp message templates, without their content. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ListWhatsappTemplatesResponse result = apiInstance.whatsappTemplates();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappTemplates");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**ListWhatsappTemplatesResponse**](ListWhatsappTemplatesResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## whatsappTemplatesWithHttpInfo

> ApiResponse<ListWhatsappTemplatesResponse> whatsappTemplatesWithHttpInfo()

List WhatsApp templates

Returns your WhatsApp message templates, without their content. The API key needs the **whatsapp** scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetWhatsappInteractiveResponse;
import com.parinfinity.model.GetWhatsappMessageStatusResponse;
import com.parinfinity.model.GetWhatsappTemplateResponse;
import com.parinfinity.model.ListWhatsappBusinessesResponse;
import com.parinfinity.model.ListWhatsappInteractivesResponse;
import com.parinfinity.model.ListWhatsappNumbersResponse;
import com.parinfinity.model.ListWhatsappTemplatesResponse;
import com.parinfinity.model.SendWhatsappMessageRequest;
import com.parinfinity.model.SendWhatsappMessageResponse;
import java.util.*;
import com.parinfinity.api.WhatsAppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        WhatsAppApi apiInstance = new WhatsAppApi(defaultClient);
        try {
            ApiResponse<ListWhatsappTemplatesResponse> response = apiInstance.whatsappTemplatesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling WhatsAppApi#whatsappTemplates");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

ApiResponse<[**ListWhatsappTemplatesResponse**](ListWhatsappTemplatesResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

