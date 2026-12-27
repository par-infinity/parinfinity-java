# RcsApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**listRcsAgents**](RcsApi.md#listRcsAgents) | **GET** /rcs/agents/ | List your RCS agents |
| [**listRcsAgentsWithHttpInfo**](RcsApi.md#listRcsAgentsWithHttpInfo) | **GET** /rcs/agents/ | List your RCS agents |
| [**listRcsTemplates**](RcsApi.md#listRcsTemplates) | **GET** /rcs/templates/ | List your RCS templates |
| [**listRcsTemplatesWithHttpInfo**](RcsApi.md#listRcsTemplatesWithHttpInfo) | **GET** /rcs/templates/ | List your RCS templates |
| [**rcsCapabilities**](RcsApi.md#rcsCapabilities) | **GET** /rcs/capabilities/ | Check if a number can receive RCS |
| [**rcsCapabilitiesWithHttpInfo**](RcsApi.md#rcsCapabilitiesWithHttpInfo) | **GET** /rcs/capabilities/ | Check if a number can receive RCS |
| [**rcsMessageStatus**](RcsApi.md#rcsMessageStatus) | **GET** /rcs/status/ | Get the status of an RCS message |
| [**rcsMessageStatusWithHttpInfo**](RcsApi.md#rcsMessageStatusWithHttpInfo) | **GET** /rcs/status/ | Get the status of an RCS message |
| [**revokeRcsMessage**](RcsApi.md#revokeRcsMessage) | **POST** /rcs/revoke/ | Take back an RCS message |
| [**revokeRcsMessageWithHttpInfo**](RcsApi.md#revokeRcsMessageWithHttpInfo) | **POST** /rcs/revoke/ | Take back an RCS message |
| [**sendRcsMessage**](RcsApi.md#sendRcsMessage) | **POST** /rcs/send/ | Send an RCS message |
| [**sendRcsMessageWithHttpInfo**](RcsApi.md#sendRcsMessageWithHttpInfo) | **POST** /rcs/send/ | Send an RCS message |



## listRcsAgents

> ListRcsAgentsResponse listRcsAgents()

List your RCS agents

The API key needs the **rcs** scope and RCS must be active on your account. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        try {
            ListRcsAgentsResponse result = apiInstance.listRcsAgents();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#listRcsAgents");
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

[**ListRcsAgentsResponse**](ListRcsAgentsResponse.md)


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
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## listRcsAgentsWithHttpInfo

> ApiResponse<ListRcsAgentsResponse> listRcsAgentsWithHttpInfo()

List your RCS agents

The API key needs the **rcs** scope and RCS must be active on your account. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        try {
            ApiResponse<ListRcsAgentsResponse> response = apiInstance.listRcsAgentsWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#listRcsAgents");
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

ApiResponse<[**ListRcsAgentsResponse**](ListRcsAgentsResponse.md)>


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
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## listRcsTemplates

> ListRcsTemplatesResponse listRcsTemplates()

List your RCS templates

The API key needs the **rcs** scope and RCS must be active on your account. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        try {
            ListRcsTemplatesResponse result = apiInstance.listRcsTemplates();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#listRcsTemplates");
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

[**ListRcsTemplatesResponse**](ListRcsTemplatesResponse.md)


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
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## listRcsTemplatesWithHttpInfo

> ApiResponse<ListRcsTemplatesResponse> listRcsTemplatesWithHttpInfo()

List your RCS templates

The API key needs the **rcs** scope and RCS must be active on your account. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        try {
            ApiResponse<ListRcsTemplatesResponse> response = apiInstance.listRcsTemplatesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#listRcsTemplates");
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

ApiResponse<[**ListRcsTemplatesResponse**](ListRcsTemplatesResponse.md)>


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
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## rcsCapabilities

> RcsCapabilitiesResponse rcsCapabilities(from, to)

Check if a number can receive RCS

The API key needs the **rcs** scope and RCS must be active on your account.  &#x60;reachable&#x60; is &#x60;false&#x60; when the phone has no RCS, or when your agent is not launched on its network. &#x60;features&#x60; lists what the phone supports. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        String from = "my-agent"; // String | Agent ID
        String to = "12025550123"; // String | Number in international format
        try {
            RcsCapabilitiesResponse result = apiInstance.rcsCapabilities(from, to);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#rcsCapabilities");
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
| **from** | **String**| Agent ID | |
| **to** | **String**| Number in international format | |

### Return type

[**RcsCapabilitiesResponse**](RcsCapabilitiesResponse.md)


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
| **502** | Bad Gateway |  -  |
| **503** | Service Unavailable |  -  |

## rcsCapabilitiesWithHttpInfo

> ApiResponse<RcsCapabilitiesResponse> rcsCapabilitiesWithHttpInfo(from, to)

Check if a number can receive RCS

The API key needs the **rcs** scope and RCS must be active on your account.  &#x60;reachable&#x60; is &#x60;false&#x60; when the phone has no RCS, or when your agent is not launched on its network. &#x60;features&#x60; lists what the phone supports. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        String from = "my-agent"; // String | Agent ID
        String to = "12025550123"; // String | Number in international format
        try {
            ApiResponse<RcsCapabilitiesResponse> response = apiInstance.rcsCapabilitiesWithHttpInfo(from, to);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#rcsCapabilities");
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
| **from** | **String**| Agent ID | |
| **to** | **String**| Number in international format | |

### Return type

ApiResponse<[**RcsCapabilitiesResponse**](RcsCapabilitiesResponse.md)>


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
| **502** | Bad Gateway |  -  |
| **503** | Service Unavailable |  -  |


## rcsMessageStatus

> RcsMessageStatusResponse rcsMessageStatus(messageId)

Get the status of an RCS message

The API key needs the **rcs** scope and RCS must be active on your account.  &#x60;status&#x60; is &#x60;queued&#x60;, &#x60;sent&#x60;, &#x60;delivered&#x60;, &#x60;read&#x60;, &#x60;failed&#x60;, &#x60;revoked&#x60;, or &#x60;expired&#x60; (its &#x60;ttl&#x60; ended before it was delivered). 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        String messageId = "0b7f2c3e-6a41-4c2d-9d55-2f1e8a7b9c10"; // String | `id` from **Send an RCS message**
        try {
            RcsMessageStatusResponse result = apiInstance.rcsMessageStatus(messageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#rcsMessageStatus");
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
| **messageId** | **String**| &#x60;id&#x60; from **Send an RCS message** | |

### Return type

[**RcsMessageStatusResponse**](RcsMessageStatusResponse.md)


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

## rcsMessageStatusWithHttpInfo

> ApiResponse<RcsMessageStatusResponse> rcsMessageStatusWithHttpInfo(messageId)

Get the status of an RCS message

The API key needs the **rcs** scope and RCS must be active on your account.  &#x60;status&#x60; is &#x60;queued&#x60;, &#x60;sent&#x60;, &#x60;delivered&#x60;, &#x60;read&#x60;, &#x60;failed&#x60;, &#x60;revoked&#x60;, or &#x60;expired&#x60; (its &#x60;ttl&#x60; ended before it was delivered). 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        String messageId = "0b7f2c3e-6a41-4c2d-9d55-2f1e8a7b9c10"; // String | `id` from **Send an RCS message**
        try {
            ApiResponse<RcsMessageStatusResponse> response = apiInstance.rcsMessageStatusWithHttpInfo(messageId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#rcsMessageStatus");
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
| **messageId** | **String**| &#x60;id&#x60; from **Send an RCS message** | |

### Return type

ApiResponse<[**RcsMessageStatusResponse**](RcsMessageStatusResponse.md)>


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


## revokeRcsMessage

> RevokeRcsMessageResponse revokeRcsMessage(revokeRcsMessageRequest)

Take back an RCS message

The API key needs the **rcs** scope and RCS must be active on your account.  Works while the message is &#x60;sent&#x60; and not delivered yet. &#x60;revoked&#x60; is &#x60;false&#x60; when it was too late. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        RevokeRcsMessageRequest revokeRcsMessageRequest = new RevokeRcsMessageRequest(); // RevokeRcsMessageRequest | 
        try {
            RevokeRcsMessageResponse result = apiInstance.revokeRcsMessage(revokeRcsMessageRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#revokeRcsMessage");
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
| **revokeRcsMessageRequest** | [**RevokeRcsMessageRequest**](RevokeRcsMessageRequest.md)|  | |

### Return type

[**RevokeRcsMessageResponse**](RevokeRcsMessageResponse.md)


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
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |
| **502** | Bad Gateway |  -  |
| **503** | Service Unavailable |  -  |

## revokeRcsMessageWithHttpInfo

> ApiResponse<RevokeRcsMessageResponse> revokeRcsMessageWithHttpInfo(revokeRcsMessageRequest)

Take back an RCS message

The API key needs the **rcs** scope and RCS must be active on your account.  Works while the message is &#x60;sent&#x60; and not delivered yet. &#x60;revoked&#x60; is &#x60;false&#x60; when it was too late. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        RevokeRcsMessageRequest revokeRcsMessageRequest = new RevokeRcsMessageRequest(); // RevokeRcsMessageRequest | 
        try {
            ApiResponse<RevokeRcsMessageResponse> response = apiInstance.revokeRcsMessageWithHttpInfo(revokeRcsMessageRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#revokeRcsMessage");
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
| **revokeRcsMessageRequest** | [**RevokeRcsMessageRequest**](RevokeRcsMessageRequest.md)|  | |

### Return type

ApiResponse<[**RevokeRcsMessageResponse**](RevokeRcsMessageResponse.md)>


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
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |
| **502** | Bad Gateway |  -  |
| **503** | Service Unavailable |  -  |


## sendRcsMessage

> SendRcsMessageResponse sendRcsMessage(sendRcsMessageRequest)

Send an RCS message

The API key needs the **rcs** scope and RCS must be active on your account. Your main KYC must be completed.  What to send depends on &#x60;message_type&#x60;:  - &#x60;text&#x60;: &#x60;message&#x60; (up to 3072 characters). - &#x60;file&#x60;: &#x60;media_id&#x60; (from **Media**) or &#x60;link&#x60;, and optionally &#x60;thumbnail&#x60;. Links must be public and must not redirect. - &#x60;card&#x60;: &#x60;card&#x60;, one rich card. - &#x60;carousel&#x60;: &#x60;cards&#x60;, 2 to 10 rich cards, and optionally &#x60;card_width&#x60;. - &#x60;template&#x60;: &#x60;template_id&#x60; and its &#x60;variables&#x60;. Templates are made on **RCS → Templates**.  &#x60;suggestions&#x60; adds up to 11 buttons below the message (reply, open a link, call, show or share a location, calendar event, copy text). A card has up to 4 of its own.  The answer is &#x60;200&#x60; also when Google refused the message: check &#x60;status&#x60; (&#x60;sent&#x60; or &#x60;failed&#x60;). &#x60;error_code&#x60; &#x60;404&#x60; means that the number cannot be reached by RCS with this agent: send it another way, for example by SMS. &#x60;503&#x60; in &#x60;error_code&#x60; means Google was busy and did not take the message.  A message is charged when it is delivered: the text rate of your RCS rate plan for &#x60;text&#x60;, the rich rate for everything else. If RCS is blocked in your rate plan, the answer is &#x60;403&#x60;.  A number on your opt-out list for RCS answers &#x60;403&#x60;. After a user taps **Unsubscribe** in Google Messages, only messages with &#x60;traffic_type&#x60; &#x60;authentication&#x60;, &#x60;service_request&#x60; or &#x60;acknowledgement&#x60; can be sent to them. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        SendRcsMessageRequest sendRcsMessageRequest = new SendRcsMessageRequest(); // SendRcsMessageRequest | 
        try {
            SendRcsMessageResponse result = apiInstance.sendRcsMessage(sendRcsMessageRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#sendRcsMessage");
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
| **sendRcsMessageRequest** | [**SendRcsMessageRequest**](SendRcsMessageRequest.md)|  | |

### Return type

[**SendRcsMessageResponse**](SendRcsMessageResponse.md)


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

## sendRcsMessageWithHttpInfo

> ApiResponse<SendRcsMessageResponse> sendRcsMessageWithHttpInfo(sendRcsMessageRequest)

Send an RCS message

The API key needs the **rcs** scope and RCS must be active on your account. Your main KYC must be completed.  What to send depends on &#x60;message_type&#x60;:  - &#x60;text&#x60;: &#x60;message&#x60; (up to 3072 characters). - &#x60;file&#x60;: &#x60;media_id&#x60; (from **Media**) or &#x60;link&#x60;, and optionally &#x60;thumbnail&#x60;. Links must be public and must not redirect. - &#x60;card&#x60;: &#x60;card&#x60;, one rich card. - &#x60;carousel&#x60;: &#x60;cards&#x60;, 2 to 10 rich cards, and optionally &#x60;card_width&#x60;. - &#x60;template&#x60;: &#x60;template_id&#x60; and its &#x60;variables&#x60;. Templates are made on **RCS → Templates**.  &#x60;suggestions&#x60; adds up to 11 buttons below the message (reply, open a link, call, show or share a location, calendar event, copy text). A card has up to 4 of its own.  The answer is &#x60;200&#x60; also when Google refused the message: check &#x60;status&#x60; (&#x60;sent&#x60; or &#x60;failed&#x60;). &#x60;error_code&#x60; &#x60;404&#x60; means that the number cannot be reached by RCS with this agent: send it another way, for example by SMS. &#x60;503&#x60; in &#x60;error_code&#x60; means Google was busy and did not take the message.  A message is charged when it is delivered: the text rate of your RCS rate plan for &#x60;text&#x60;, the rich rate for everything else. If RCS is blocked in your rate plan, the answer is &#x60;403&#x60;.  A number on your opt-out list for RCS answers &#x60;403&#x60;. After a user taps **Unsubscribe** in Google Messages, only messages with &#x60;traffic_type&#x60; &#x60;authentication&#x60;, &#x60;service_request&#x60; or &#x60;acknowledgement&#x60; can be sent to them. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ListRcsAgentsResponse;
import com.parinfinity.model.ListRcsTemplatesResponse;
import com.parinfinity.model.RcsCapabilitiesResponse;
import com.parinfinity.model.RcsMessageStatusResponse;
import com.parinfinity.model.RevokeRcsMessageRequest;
import com.parinfinity.model.RevokeRcsMessageResponse;
import com.parinfinity.model.SendRcsMessageRequest;
import com.parinfinity.model.SendRcsMessageResponse;
import java.util.*;
import com.parinfinity.api.RcsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        RcsApi apiInstance = new RcsApi(defaultClient);
        SendRcsMessageRequest sendRcsMessageRequest = new SendRcsMessageRequest(); // SendRcsMessageRequest | 
        try {
            ApiResponse<SendRcsMessageResponse> response = apiInstance.sendRcsMessageWithHttpInfo(sendRcsMessageRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling RcsApi#sendRcsMessage");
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
| **sendRcsMessageRequest** | [**SendRcsMessageRequest**](SendRcsMessageRequest.md)|  | |

### Return type

ApiResponse<[**SendRcsMessageResponse**](SendRcsMessageResponse.md)>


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

