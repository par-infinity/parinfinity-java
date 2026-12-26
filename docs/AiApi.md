# AiApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createChatCompletion**](AiApi.md#createChatCompletion) | **POST** /ai/chat/completions/ | Chat completion |
| [**createChatCompletionWithHttpInfo**](AiApi.md#createChatCompletionWithHttpInfo) | **POST** /ai/chat/completions/ | Chat completion |
| [**createTranscription**](AiApi.md#createTranscription) | **POST** /ai/audio/transcriptions/ | Transcribe audio |
| [**createTranscriptionWithHttpInfo**](AiApi.md#createTranscriptionWithHttpInfo) | **POST** /ai/audio/transcriptions/ | Transcribe audio |
| [**getAIRequest**](AiApi.md#getAIRequest) | **GET** /ai/requests/{request_id}/ | Get an AI request |
| [**getAIRequestWithHttpInfo**](AiApi.md#getAIRequestWithHttpInfo) | **GET** /ai/requests/{request_id}/ | Get an AI request |



## createChatCompletion

> AIRequest createChatCompletion(idempotencyKey, chatCompletionRequest)

Chat completion

Send a conversation to a model and get its answer. The answer is in &#x60;result&#x60;.  Tools are never run by us: when the model wants one, &#x60;result&#x60; has the tool call for you to run. Streaming is not available: leave &#x60;stream&#x60; out. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIRequest;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import java.util.*;
import com.parinfinity.api.AiApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AiApi apiInstance = new AiApi(defaultClient);
        String idempotencyKey = "order-1042-summary"; // String | 8 to 128 characters, different for each new request.
        ChatCompletionRequest chatCompletionRequest = new ChatCompletionRequest(); // ChatCompletionRequest | 
        try {
            AIRequest result = apiInstance.createChatCompletion(idempotencyKey, chatCompletionRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createChatCompletion");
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
| **idempotencyKey** | **String**| 8 to 128 characters, different for each new request. | |
| **chatCompletionRequest** | [**ChatCompletionRequest**](ChatCompletionRequest.md)|  | |

### Return type

[**AIRequest**](AIRequest.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Completed |  -  |
| **202** | Not finished yet, or the charge is still being settled; ask again with **Get an AI request** |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or the account changed meanwhile; try again |  -  |
| **413** | The request is too large |  -  |
| **415** | Unsupported Media Type |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **501** | Streaming is not available |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

## createChatCompletionWithHttpInfo

> ApiResponse<AIRequest> createChatCompletionWithHttpInfo(idempotencyKey, chatCompletionRequest)

Chat completion

Send a conversation to a model and get its answer. The answer is in &#x60;result&#x60;.  Tools are never run by us: when the model wants one, &#x60;result&#x60; has the tool call for you to run. Streaming is not available: leave &#x60;stream&#x60; out. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIRequest;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import java.util.*;
import com.parinfinity.api.AiApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AiApi apiInstance = new AiApi(defaultClient);
        String idempotencyKey = "order-1042-summary"; // String | 8 to 128 characters, different for each new request.
        ChatCompletionRequest chatCompletionRequest = new ChatCompletionRequest(); // ChatCompletionRequest | 
        try {
            ApiResponse<AIRequest> response = apiInstance.createChatCompletionWithHttpInfo(idempotencyKey, chatCompletionRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createChatCompletion");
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
| **idempotencyKey** | **String**| 8 to 128 characters, different for each new request. | |
| **chatCompletionRequest** | [**ChatCompletionRequest**](ChatCompletionRequest.md)|  | |

### Return type

ApiResponse<[**AIRequest**](AIRequest.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Completed |  -  |
| **202** | Not finished yet, or the charge is still being settled; ask again with **Get an AI request** |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or the account changed meanwhile; try again |  -  |
| **413** | The request is too large |  -  |
| **415** | Unsupported Media Type |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **501** | Streaming is not available |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |


## createTranscription

> AIRequest createTranscription(idempotencyKey, _file, model, extraArgs, async)

Transcribe audio

Turn an audio file into text. By default the file is queued and the answer is &#x60;202&#x60;: ask for the result with **Get an AI request**. With &#x60;async&#x60; &#x3D; &#x60;false&#x60; the answer has the result. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIRequest;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import java.util.*;
import com.parinfinity.api.AiApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AiApi apiInstance = new AiApi(defaultClient);
        String idempotencyKey = "order-1042-summary"; // String | 8 to 128 characters, different for each new request.
        File _file = new File("/path/to/file"); // File | The audio file. Size and length are limited by your account.
        String model = "model_example"; // String | A model enabled for your account.
        String extraArgs = "extraArgs_example"; // String | Optional JSON text with `language`, `prompt` or `temperature`.
        String async = "true"; // String | `false`: wait for the result.
        try {
            AIRequest result = apiInstance.createTranscription(idempotencyKey, _file, model, extraArgs, async);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createTranscription");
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
| **idempotencyKey** | **String**| 8 to 128 characters, different for each new request. | |
| **_file** | **File**| The audio file. Size and length are limited by your account. | |
| **model** | **String**| A model enabled for your account. | |
| **extraArgs** | **String**| Optional JSON text with &#x60;language&#x60;, &#x60;prompt&#x60; or &#x60;temperature&#x60;. | [optional] |
| **async** | **String**| &#x60;false&#x60;: wait for the result. | [optional] [default to true] [enum: true, false] |

### Return type

[**AIRequest**](AIRequest.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Completed |  -  |
| **202** | Not finished yet, or the charge is still being settled; ask again with **Get an AI request** |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or the account changed meanwhile; try again |  -  |
| **413** | The file is too large or too long |  -  |
| **415** | The audio format is not supported |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

## createTranscriptionWithHttpInfo

> ApiResponse<AIRequest> createTranscriptionWithHttpInfo(idempotencyKey, _file, model, extraArgs, async)

Transcribe audio

Turn an audio file into text. By default the file is queued and the answer is &#x60;202&#x60;: ask for the result with **Get an AI request**. With &#x60;async&#x60; &#x3D; &#x60;false&#x60; the answer has the result. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIRequest;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import java.util.*;
import com.parinfinity.api.AiApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AiApi apiInstance = new AiApi(defaultClient);
        String idempotencyKey = "order-1042-summary"; // String | 8 to 128 characters, different for each new request.
        File _file = new File("/path/to/file"); // File | The audio file. Size and length are limited by your account.
        String model = "model_example"; // String | A model enabled for your account.
        String extraArgs = "extraArgs_example"; // String | Optional JSON text with `language`, `prompt` or `temperature`.
        String async = "true"; // String | `false`: wait for the result.
        try {
            ApiResponse<AIRequest> response = apiInstance.createTranscriptionWithHttpInfo(idempotencyKey, _file, model, extraArgs, async);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createTranscription");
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
| **idempotencyKey** | **String**| 8 to 128 characters, different for each new request. | |
| **_file** | **File**| The audio file. Size and length are limited by your account. | |
| **model** | **String**| A model enabled for your account. | |
| **extraArgs** | **String**| Optional JSON text with &#x60;language&#x60;, &#x60;prompt&#x60; or &#x60;temperature&#x60;. | [optional] |
| **async** | **String**| &#x60;false&#x60;: wait for the result. | [optional] [default to true] [enum: true, false] |

### Return type

ApiResponse<[**AIRequest**](AIRequest.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Completed |  -  |
| **202** | Not finished yet, or the charge is still being settled; ask again with **Get an AI request** |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or the account changed meanwhile; try again |  -  |
| **413** | The file is too large or too long |  -  |
| **415** | The audio format is not supported |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |


## getAIRequest

> AIRequest getAIRequest(requestId)

Get an AI request

The state, result, usage and charge of one of your AI requests. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIRequest;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import java.util.*;
import com.parinfinity.api.AiApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AiApi apiInstance = new AiApi(defaultClient);
        String requestId = "requestId_example"; // String | `request_id` from the answer of the request
        try {
            AIRequest result = apiInstance.getAIRequest(requestId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#getAIRequest");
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
| **requestId** | **String**| &#x60;request_id&#x60; from the answer of the request | |

### Return type

[**AIRequest**](AIRequest.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Completed |  -  |
| **202** | Not finished yet, or the charge is still being settled; ask again with **Get an AI request** |  -  |
| **401** | Missing or invalid API key |  -  |
| **403** | The API key has no ai scope |  -  |
| **404** | Request not found |  -  |
| **405** | Method Not Allowed |  -  |
| **429** | API rate limit exceeded |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

## getAIRequestWithHttpInfo

> ApiResponse<AIRequest> getAIRequestWithHttpInfo(requestId)

Get an AI request

The state, result, usage and charge of one of your AI requests. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIRequest;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import java.util.*;
import com.parinfinity.api.AiApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        AiApi apiInstance = new AiApi(defaultClient);
        String requestId = "requestId_example"; // String | `request_id` from the answer of the request
        try {
            ApiResponse<AIRequest> response = apiInstance.getAIRequestWithHttpInfo(requestId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#getAIRequest");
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
| **requestId** | **String**| &#x60;request_id&#x60; from the answer of the request | |

### Return type

ApiResponse<[**AIRequest**](AIRequest.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Completed |  -  |
| **202** | Not finished yet, or the charge is still being settled; ask again with **Get an AI request** |  -  |
| **401** | Missing or invalid API key |  -  |
| **403** | The API key has no ai scope |  -  |
| **404** | Request not found |  -  |
| **405** | Method Not Allowed |  -  |
| **429** | API rate limit exceeded |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

