# AccountApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**clientBalance**](AccountApi.md#clientBalance) | **GET** /balance/ | Get Balance |
| [**clientBalanceWithHttpInfo**](AccountApi.md#clientBalanceWithHttpInfo) | **GET** /balance/ | Get Balance |
| [**clientKYC**](AccountApi.md#clientKYC) | **GET** /kyc/{kyc_id}/ | Get KYC |
| [**clientKYCWithHttpInfo**](AccountApi.md#clientKYCWithHttpInfo) | **GET** /kyc/{kyc_id}/ | Get KYC |
| [**clientKYCs**](AccountApi.md#clientKYCs) | **GET** /kyc/ | Get KYC&#39;s |
| [**clientKYCsWithHttpInfo**](AccountApi.md#clientKYCsWithHttpInfo) | **GET** /kyc/ | Get KYC&#39;s |
| [**clientKYCsPost**](AccountApi.md#clientKYCsPost) | **POST** /kyc/ | Create KYC |
| [**clientKYCsPostWithHttpInfo**](AccountApi.md#clientKYCsPostWithHttpInfo) | **POST** /kyc/ | Create KYC |
| [**clientKycDocuments**](AccountApi.md#clientKycDocuments) | **POST** /kyc/documents/ | Attach Document |
| [**clientKycDocumentsWithHttpInfo**](AccountApi.md#clientKycDocumentsWithHttpInfo) | **POST** /kyc/documents/ | Attach Document |
| [**kycTypes**](AccountApi.md#kycTypes) | **GET** /kyc/types/ | Get KYC Types |
| [**kycTypesWithHttpInfo**](AccountApi.md#kycTypesWithHttpInfo) | **GET** /kyc/types/ | Get KYC Types |
| [**smsReports**](AccountApi.md#smsReports) | **GET** /reports/sms/ | Get SMS Reports |
| [**smsReportsWithHttpInfo**](AccountApi.md#smsReportsWithHttpInfo) | **GET** /reports/sms/ | Get SMS Reports |
| [**voiceReports**](AccountApi.md#voiceReports) | **GET** /reports/voice/ | Get Voice Reports |
| [**voiceReportsWithHttpInfo**](AccountApi.md#voiceReportsWithHttpInfo) | **GET** /reports/voice/ | Get Voice Reports |



## clientBalance

> Balance clientBalance()

Get Balance

Get your current balance 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        try {
            Balance result = apiInstance.clientBalance();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientBalance");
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

[**Balance**](Balance.md)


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

## clientBalanceWithHttpInfo

> ApiResponse<Balance> clientBalanceWithHttpInfo()

Get Balance

Get your current balance 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        try {
            ApiResponse<Balance> response = apiInstance.clientBalanceWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientBalance");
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

ApiResponse<[**Balance**](Balance.md)>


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


## clientKYC

> GetClientKYC clientKYC(kycId)

Get KYC

Returns KYC information for particular KYC. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        String kycId = "kycId_example"; // String | Unique ID of the KYC
        try {
            GetClientKYC result = apiInstance.clientKYC(kycId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKYC");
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
| **kycId** | **String**| Unique ID of the KYC | |

### Return type

[**GetClientKYC**](GetClientKYC.md)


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

## clientKYCWithHttpInfo

> ApiResponse<GetClientKYC> clientKYCWithHttpInfo(kycId)

Get KYC

Returns KYC information for particular KYC. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        String kycId = "kycId_example"; // String | Unique ID of the KYC
        try {
            ApiResponse<GetClientKYC> response = apiInstance.clientKYCWithHttpInfo(kycId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKYC");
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
| **kycId** | **String**| Unique ID of the KYC | |

### Return type

ApiResponse<[**GetClientKYC**](GetClientKYC.md)>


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


## clientKYCs

> GetClientKYCs clientKYCs(pageNumber, pageSize)

Get KYC&#39;s

Returns a list of KYC&#39;s 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        try {
            GetClientKYCs result = apiInstance.clientKYCs(pageNumber, pageSize);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKYCs");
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
| **pageNumber** | **Integer**| Page number, starting at 1 | [optional] [default to 1] |
| **pageSize** | **Integer**| Items per page | [optional] [default to 10] |

### Return type

[**GetClientKYCs**](GetClientKYCs.md)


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

## clientKYCsWithHttpInfo

> ApiResponse<GetClientKYCs> clientKYCsWithHttpInfo(pageNumber, pageSize)

Get KYC&#39;s

Returns a list of KYC&#39;s 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        try {
            ApiResponse<GetClientKYCs> response = apiInstance.clientKYCsWithHttpInfo(pageNumber, pageSize);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKYCs");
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
| **pageNumber** | **Integer**| Page number, starting at 1 | [optional] [default to 1] |
| **pageSize** | **Integer**| Items per page | [optional] [default to 10] |

### Return type

ApiResponse<[**GetClientKYCs**](GetClientKYCs.md)>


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


## clientKYCsPost

> CreateKYCResponse clientKYCsPost(createKYCRequest)

Create KYC

Create a new KYC. The fields needed depend on &#x60;kyc_type&#x60;. Countries are country names, as in the portal&#39;s lists. A missing or wrong field answers &#x60;403&#x60; with the reason. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        CreateKYCRequest createKYCRequest = new CreateKYCRequest(); // CreateKYCRequest | 
        try {
            CreateKYCResponse result = apiInstance.clientKYCsPost(createKYCRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKYCsPost");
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
| **createKYCRequest** | [**CreateKYCRequest**](CreateKYCRequest.md)|  | |

### Return type

[**CreateKYCResponse**](CreateKYCResponse.md)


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

## clientKYCsPostWithHttpInfo

> ApiResponse<CreateKYCResponse> clientKYCsPostWithHttpInfo(createKYCRequest)

Create KYC

Create a new KYC. The fields needed depend on &#x60;kyc_type&#x60;. Countries are country names, as in the portal&#39;s lists. A missing or wrong field answers &#x60;403&#x60; with the reason. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        CreateKYCRequest createKYCRequest = new CreateKYCRequest(); // CreateKYCRequest | 
        try {
            ApiResponse<CreateKYCResponse> response = apiInstance.clientKYCsPostWithHttpInfo(createKYCRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKYCsPost");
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
| **createKYCRequest** | [**CreateKYCRequest**](CreateKYCRequest.md)|  | |

### Return type

ApiResponse<[**CreateKYCResponse**](CreateKYCResponse.md)>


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


## clientKycDocuments

> UploadKYCDocumentResponse clientKycDocuments(mediaFile, mediaName, kycId, kycDocType)

Attach Document

Attach KYC documents to the KYC record 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        File mediaFile = new File("/path/to/file"); // File | 
        String mediaName = "mediaName_example"; // String | 
        String kycId = "kycId_example"; // String | 
        String kycDocType = "kycDocType_example"; // String | 
        try {
            UploadKYCDocumentResponse result = apiInstance.clientKycDocuments(mediaFile, mediaName, kycId, kycDocType);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKycDocuments");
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
| **mediaFile** | **File**|  | |
| **mediaName** | **String**|  | |
| **kycId** | **String**|  | |
| **kycDocType** | **String**|  | |

### Return type

[**UploadKYCDocumentResponse**](UploadKYCDocumentResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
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

## clientKycDocumentsWithHttpInfo

> ApiResponse<UploadKYCDocumentResponse> clientKycDocumentsWithHttpInfo(mediaFile, mediaName, kycId, kycDocType)

Attach Document

Attach KYC documents to the KYC record 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        File mediaFile = new File("/path/to/file"); // File | 
        String mediaName = "mediaName_example"; // String | 
        String kycId = "kycId_example"; // String | 
        String kycDocType = "kycDocType_example"; // String | 
        try {
            ApiResponse<UploadKYCDocumentResponse> response = apiInstance.clientKycDocumentsWithHttpInfo(mediaFile, mediaName, kycId, kycDocType);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#clientKycDocuments");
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
| **mediaFile** | **File**|  | |
| **mediaName** | **String**|  | |
| **kycId** | **String**|  | |
| **kycDocType** | **String**|  | |

### Return type

ApiResponse<[**UploadKYCDocumentResponse**](UploadKYCDocumentResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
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


## kycTypes

> GetKycTypes kycTypes()

Get KYC Types

Returns list of KYC Types Available 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        try {
            GetKycTypes result = apiInstance.kycTypes();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#kycTypes");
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

[**GetKycTypes**](GetKycTypes.md)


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

## kycTypesWithHttpInfo

> ApiResponse<GetKycTypes> kycTypesWithHttpInfo()

Get KYC Types

Returns list of KYC Types Available 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        try {
            ApiResponse<GetKycTypes> response = apiInstance.kycTypesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#kycTypes");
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

ApiResponse<[**GetKycTypes**](GetKycTypes.md)>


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


## smsReports

> GetSMSReports smsReports(pageNumber, pageSize, sort, startDate, endDate, countryCode, source, destination, direction)

Get SMS Reports

Get SMS EDR 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String sort = "country_code,destination"; // String | One or more of `country_code`, `source`, `destination` and `direction`, separated by commas. A `-` before a field sorts descending.
        String startDate = "01-01-2026"; // String | First UTC day, DD-MM-YYYY. Default: 30 days before `end_date`.
        String endDate = "01-01-2026"; // String | Last UTC day, DD-MM-YYYY. Default: today.
        String countryCode = "1"; // String | Filter by Country Code
        String source = "Test"; // String | Filter by Source Address
        String destination = "15559281231"; // String | Filter by Destination
        String direction = "IN"; // String | Filter by Direction
        try {
            GetSMSReports result = apiInstance.smsReports(pageNumber, pageSize, sort, startDate, endDate, countryCode, source, destination, direction);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#smsReports");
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
| **pageNumber** | **Integer**| Page number, starting at 1 | [optional] [default to 1] |
| **pageSize** | **Integer**| Items per page | [optional] [default to 10] |
| **sort** | **String**| One or more of &#x60;country_code&#x60;, &#x60;source&#x60;, &#x60;destination&#x60; and &#x60;direction&#x60;, separated by commas. A &#x60;-&#x60; before a field sorts descending. | [optional] |
| **startDate** | **String**| First UTC day, DD-MM-YYYY. Default: 30 days before &#x60;end_date&#x60;. | [optional] |
| **endDate** | **String**| Last UTC day, DD-MM-YYYY. Default: today. | [optional] |
| **countryCode** | **String**| Filter by Country Code | [optional] |
| **source** | **String**| Filter by Source Address | [optional] |
| **destination** | **String**| Filter by Destination | [optional] |
| **direction** | **String**| Filter by Direction | [optional] [enum: IN, OUT] |

### Return type

[**GetSMSReports**](GetSMSReports.md)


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

## smsReportsWithHttpInfo

> ApiResponse<GetSMSReports> smsReportsWithHttpInfo(pageNumber, pageSize, sort, startDate, endDate, countryCode, source, destination, direction)

Get SMS Reports

Get SMS EDR 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String sort = "country_code,destination"; // String | One or more of `country_code`, `source`, `destination` and `direction`, separated by commas. A `-` before a field sorts descending.
        String startDate = "01-01-2026"; // String | First UTC day, DD-MM-YYYY. Default: 30 days before `end_date`.
        String endDate = "01-01-2026"; // String | Last UTC day, DD-MM-YYYY. Default: today.
        String countryCode = "1"; // String | Filter by Country Code
        String source = "Test"; // String | Filter by Source Address
        String destination = "15559281231"; // String | Filter by Destination
        String direction = "IN"; // String | Filter by Direction
        try {
            ApiResponse<GetSMSReports> response = apiInstance.smsReportsWithHttpInfo(pageNumber, pageSize, sort, startDate, endDate, countryCode, source, destination, direction);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#smsReports");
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
| **pageNumber** | **Integer**| Page number, starting at 1 | [optional] [default to 1] |
| **pageSize** | **Integer**| Items per page | [optional] [default to 10] |
| **sort** | **String**| One or more of &#x60;country_code&#x60;, &#x60;source&#x60;, &#x60;destination&#x60; and &#x60;direction&#x60;, separated by commas. A &#x60;-&#x60; before a field sorts descending. | [optional] |
| **startDate** | **String**| First UTC day, DD-MM-YYYY. Default: 30 days before &#x60;end_date&#x60;. | [optional] |
| **endDate** | **String**| Last UTC day, DD-MM-YYYY. Default: today. | [optional] |
| **countryCode** | **String**| Filter by Country Code | [optional] |
| **source** | **String**| Filter by Source Address | [optional] |
| **destination** | **String**| Filter by Destination | [optional] |
| **direction** | **String**| Filter by Direction | [optional] [enum: IN, OUT] |

### Return type

ApiResponse<[**GetSMSReports**](GetSMSReports.md)>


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


## voiceReports

> GetVoiceReports voiceReports(startDate, endDate, pageNumber, pageSize, page, limit, start, end, countryCode, source, destination, direction, sourceIp, caller, callee, callDirection)

Get Voice Reports

Get a newest-first page of voice CDRs from the current or legacy report backend. &#x60;start_date&#x60; and &#x60;end_date&#x60; are inclusive and may span at most 31 days. A response contains at most 100 entries. Legacy parameter aliases remain accepted for backward compatibility.  Each call has &#x60;call_id&#x60; and &#x60;recording&#x60; (&#x60;true&#x60; if the call was recorded); download a recording with &#x60;GET /call/recording/{call_id}/&#x60;. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        String startDate = "01-01-2026"; // String | Inclusive UTC start date.
        String endDate = "31-01-2026"; // String | Inclusive UTC end date; the range cannot exceed 31 days.
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        Integer page = 56; // Integer | Backward-compatible alias of `page_number`.
        Integer limit = 56; // Integer | Backward-compatible alias of `page_size`.
        String start = "start_example"; // String | Backward-compatible alias of `start_date`.
        String end = "end_example"; // String | Backward-compatible alias of `end_date`.
        String countryCode = "1"; // String | Filter by called-number country or area code.
        String source = "441111111111"; // String | Filter by caller number. Current reports use an exact match; legacy reports use a contains match.
        String destination = "15559281231"; // String | Filter by called number. Current reports use an exact match; legacy reports use a contains match.
        String direction = "IN"; // String | Filter by Direction
        String sourceIp = "192.0.2.10"; // String | Filter by caller IP. This filter applies to legacy reports only.
        String caller = "caller_example"; // String | Backward-compatible alias of `source`.
        String callee = "callee_example"; // String | Backward-compatible alias of `destination`.
        String callDirection = "IN"; // String | Backward-compatible alias of `direction`.
        try {
            GetVoiceReports result = apiInstance.voiceReports(startDate, endDate, pageNumber, pageSize, page, limit, start, end, countryCode, source, destination, direction, sourceIp, caller, callee, callDirection);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#voiceReports");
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
| **startDate** | **String**| Inclusive UTC start date. | |
| **endDate** | **String**| Inclusive UTC end date; the range cannot exceed 31 days. | |
| **pageNumber** | **Integer**| Page number, starting at 1 | [optional] [default to 1] |
| **pageSize** | **Integer**| Items per page | [optional] [default to 10] |
| **page** | **Integer**| Backward-compatible alias of &#x60;page_number&#x60;. | [optional] |
| **limit** | **Integer**| Backward-compatible alias of &#x60;page_size&#x60;. | [optional] |
| **start** | **String**| Backward-compatible alias of &#x60;start_date&#x60;. | [optional] |
| **end** | **String**| Backward-compatible alias of &#x60;end_date&#x60;. | [optional] |
| **countryCode** | **String**| Filter by called-number country or area code. | [optional] |
| **source** | **String**| Filter by caller number. Current reports use an exact match; legacy reports use a contains match. | [optional] |
| **destination** | **String**| Filter by called number. Current reports use an exact match; legacy reports use a contains match. | [optional] |
| **direction** | **String**| Filter by Direction | [optional] [enum: IN, OUT] |
| **sourceIp** | **String**| Filter by caller IP. This filter applies to legacy reports only. | [optional] |
| **caller** | **String**| Backward-compatible alias of &#x60;source&#x60;. | [optional] |
| **callee** | **String**| Backward-compatible alias of &#x60;destination&#x60;. | [optional] |
| **callDirection** | **String**| Backward-compatible alias of &#x60;direction&#x60;. | [optional] [enum: IN, OUT] |

### Return type

[**GetVoiceReports**](GetVoiceReports.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Paginated voice CDR response. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## voiceReportsWithHttpInfo

> ApiResponse<GetVoiceReports> voiceReportsWithHttpInfo(startDate, endDate, pageNumber, pageSize, page, limit, start, end, countryCode, source, destination, direction, sourceIp, caller, callee, callDirection)

Get Voice Reports

Get a newest-first page of voice CDRs from the current or legacy report backend. &#x60;start_date&#x60; and &#x60;end_date&#x60; are inclusive and may span at most 31 days. A response contains at most 100 entries. Legacy parameter aliases remain accepted for backward compatibility.  Each call has &#x60;call_id&#x60; and &#x60;recording&#x60; (&#x60;true&#x60; if the call was recorded); download a recording with &#x60;GET /call/recording/{call_id}/&#x60;. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.Balance;
import com.parinfinity.model.CreateKYCRequest;
import com.parinfinity.model.CreateKYCResponse;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.GetClientKYC;
import com.parinfinity.model.GetClientKYCs;
import com.parinfinity.model.GetKycTypes;
import com.parinfinity.model.GetSMSReports;
import com.parinfinity.model.GetVoiceReports;
import com.parinfinity.model.UploadKYCDocumentResponse;
import java.util.*;
import com.parinfinity.api.AccountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AccountApi apiInstance = new AccountApi(defaultClient);
        String startDate = "01-01-2026"; // String | Inclusive UTC start date.
        String endDate = "31-01-2026"; // String | Inclusive UTC end date; the range cannot exceed 31 days.
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        Integer page = 56; // Integer | Backward-compatible alias of `page_number`.
        Integer limit = 56; // Integer | Backward-compatible alias of `page_size`.
        String start = "start_example"; // String | Backward-compatible alias of `start_date`.
        String end = "end_example"; // String | Backward-compatible alias of `end_date`.
        String countryCode = "1"; // String | Filter by called-number country or area code.
        String source = "441111111111"; // String | Filter by caller number. Current reports use an exact match; legacy reports use a contains match.
        String destination = "15559281231"; // String | Filter by called number. Current reports use an exact match; legacy reports use a contains match.
        String direction = "IN"; // String | Filter by Direction
        String sourceIp = "192.0.2.10"; // String | Filter by caller IP. This filter applies to legacy reports only.
        String caller = "caller_example"; // String | Backward-compatible alias of `source`.
        String callee = "callee_example"; // String | Backward-compatible alias of `destination`.
        String callDirection = "IN"; // String | Backward-compatible alias of `direction`.
        try {
            ApiResponse<GetVoiceReports> response = apiInstance.voiceReportsWithHttpInfo(startDate, endDate, pageNumber, pageSize, page, limit, start, end, countryCode, source, destination, direction, sourceIp, caller, callee, callDirection);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AccountApi#voiceReports");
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
| **startDate** | **String**| Inclusive UTC start date. | |
| **endDate** | **String**| Inclusive UTC end date; the range cannot exceed 31 days. | |
| **pageNumber** | **Integer**| Page number, starting at 1 | [optional] [default to 1] |
| **pageSize** | **Integer**| Items per page | [optional] [default to 10] |
| **page** | **Integer**| Backward-compatible alias of &#x60;page_number&#x60;. | [optional] |
| **limit** | **Integer**| Backward-compatible alias of &#x60;page_size&#x60;. | [optional] |
| **start** | **String**| Backward-compatible alias of &#x60;start_date&#x60;. | [optional] |
| **end** | **String**| Backward-compatible alias of &#x60;end_date&#x60;. | [optional] |
| **countryCode** | **String**| Filter by called-number country or area code. | [optional] |
| **source** | **String**| Filter by caller number. Current reports use an exact match; legacy reports use a contains match. | [optional] |
| **destination** | **String**| Filter by called number. Current reports use an exact match; legacy reports use a contains match. | [optional] |
| **direction** | **String**| Filter by Direction | [optional] [enum: IN, OUT] |
| **sourceIp** | **String**| Filter by caller IP. This filter applies to legacy reports only. | [optional] |
| **caller** | **String**| Backward-compatible alias of &#x60;source&#x60;. | [optional] |
| **callee** | **String**| Backward-compatible alias of &#x60;destination&#x60;. | [optional] |
| **callDirection** | **String**| Backward-compatible alias of &#x60;direction&#x60;. | [optional] [enum: IN, OUT] |

### Return type

ApiResponse<[**GetVoiceReports**](GetVoiceReports.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Paginated voice CDR response. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

