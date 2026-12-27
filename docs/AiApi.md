# AiApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createChatCompletion**](AiApi.md#createChatCompletion) | **POST** /ai/chat/completions/ | Chat completion |
| [**createChatCompletionWithHttpInfo**](AiApi.md#createChatCompletionWithHttpInfo) | **POST** /ai/chat/completions/ | Chat completion |
| [**createOpenAIChatCompletion**](AiApi.md#createOpenAIChatCompletion) | **POST** /ai/openai/chat/completions/ | Chat completion (OpenAI format) |
| [**createOpenAIChatCompletionWithHttpInfo**](AiApi.md#createOpenAIChatCompletionWithHttpInfo) | **POST** /ai/openai/chat/completions/ | Chat completion (OpenAI format) |
| [**createOpenAITranscription**](AiApi.md#createOpenAITranscription) | **POST** /ai/openai/audio/transcriptions/ | Transcribe audio (OpenAI format) |
| [**createOpenAITranscriptionWithHttpInfo**](AiApi.md#createOpenAITranscriptionWithHttpInfo) | **POST** /ai/openai/audio/transcriptions/ | Transcribe audio (OpenAI format) |
| [**createTranscription**](AiApi.md#createTranscription) | **POST** /ai/audio/transcriptions/ | Transcribe audio |
| [**createTranscriptionWithHttpInfo**](AiApi.md#createTranscriptionWithHttpInfo) | **POST** /ai/audio/transcriptions/ | Transcribe audio |
| [**getAIModel**](AiApi.md#getAIModel) | **GET** /ai/openai/models/{model_id}/ | Get a model (OpenAI format) |
| [**getAIModelWithHttpInfo**](AiApi.md#getAIModelWithHttpInfo) | **GET** /ai/openai/models/{model_id}/ | Get a model (OpenAI format) |
| [**getAIRequest**](AiApi.md#getAIRequest) | **GET** /ai/requests/{request_id}/ | Get an AI request |
| [**getAIRequestWithHttpInfo**](AiApi.md#getAIRequestWithHttpInfo) | **GET** /ai/requests/{request_id}/ | Get an AI request |
| [**listAIModels**](AiApi.md#listAIModels) | **GET** /ai/openai/models/ | List models (OpenAI format) |
| [**listAIModelsWithHttpInfo**](AiApi.md#listAIModelsWithHttpInfo) | **GET** /ai/openai/models/ | List models (OpenAI format) |



## createChatCompletion

> AIRequest createChatCompletion(chatCompletionRequest, idempotencyKey)

Chat completion

Send a conversation to a model and get its answer. The answer is in &#x60;result&#x60;.  Tools are never run by us: when the model wants one, &#x60;result&#x60; has the tool call for you to run.  With &#x60;stream&#x60; &#x3D; &#x60;true&#x60; the answer is a list of server-sent events: &#x60;data:&#x60; with a part of the answer, at the end &#x60;event: settlement&#x60; and &#x60;data: [DONE]&#x60;; &#x60;event: error&#x60; if it fails.  For a library made for OpenAI, use **Chat completion (OpenAI format)**. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        ChatCompletionRequest chatCompletionRequest = new ChatCompletionRequest(); // ChatCompletionRequest | 
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        try {
            AIRequest result = apiInstance.createChatCompletion(chatCompletionRequest, idempotencyKey);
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
| **chatCompletionRequest** | [**ChatCompletionRequest**](ChatCompletionRequest.md)|  | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |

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
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

## createChatCompletionWithHttpInfo

> ApiResponse<AIRequest> createChatCompletionWithHttpInfo(chatCompletionRequest, idempotencyKey)

Chat completion

Send a conversation to a model and get its answer. The answer is in &#x60;result&#x60;.  Tools are never run by us: when the model wants one, &#x60;result&#x60; has the tool call for you to run.  With &#x60;stream&#x60; &#x3D; &#x60;true&#x60; the answer is a list of server-sent events: &#x60;data:&#x60; with a part of the answer, at the end &#x60;event: settlement&#x60; and &#x60;data: [DONE]&#x60;; &#x60;event: error&#x60; if it fails.  For a library made for OpenAI, use **Chat completion (OpenAI format)**. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        ChatCompletionRequest chatCompletionRequest = new ChatCompletionRequest(); // ChatCompletionRequest | 
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        try {
            ApiResponse<AIRequest> response = apiInstance.createChatCompletionWithHttpInfo(chatCompletionRequest, idempotencyKey);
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
| **chatCompletionRequest** | [**ChatCompletionRequest**](ChatCompletionRequest.md)|  | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |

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
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |


## createOpenAIChatCompletion

> OpenAIChatResponse createOpenAIChatCompletion(openAIChatRequest, idempotencyKey)

Chat completion (OpenAI format)

The same service as **Chat completion**, with the request and answer of OpenAI, so that libraries and tools made for OpenAI work: set the base URL to &#x60;https://api.par-infinity.com/api/v1/ai/openai&#x60; and use your API key.  With &#x60;stream&#x60; &#x3D; &#x60;true&#x60; the answer is a list of &#x60;data:&#x60; events with &#x60;chat.completion.chunk&#x60; objects, then &#x60;data: [DONE]&#x60;. Tools are never run by us: the answer has the tool call for you to run. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        OpenAIChatRequest openAIChatRequest = new OpenAIChatRequest(); // OpenAIChatRequest | 
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        try {
            OpenAIChatResponse result = apiInstance.createOpenAIChatCompletion(openAIChatRequest, idempotencyKey);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createOpenAIChatCompletion");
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
| **openAIChatRequest** | [**OpenAIChatRequest**](OpenAIChatRequest.md)|  | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |

### Return type

[**OpenAIChatResponse**](OpenAIChatResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json, text/event-stream

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or that request is still running |  -  |
| **413** | The request is too large |  -  |
| **415** | Unsupported Media Type |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

## createOpenAIChatCompletionWithHttpInfo

> ApiResponse<OpenAIChatResponse> createOpenAIChatCompletionWithHttpInfo(openAIChatRequest, idempotencyKey)

Chat completion (OpenAI format)

The same service as **Chat completion**, with the request and answer of OpenAI, so that libraries and tools made for OpenAI work: set the base URL to &#x60;https://api.par-infinity.com/api/v1/ai/openai&#x60; and use your API key.  With &#x60;stream&#x60; &#x3D; &#x60;true&#x60; the answer is a list of &#x60;data:&#x60; events with &#x60;chat.completion.chunk&#x60; objects, then &#x60;data: [DONE]&#x60;. Tools are never run by us: the answer has the tool call for you to run. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        OpenAIChatRequest openAIChatRequest = new OpenAIChatRequest(); // OpenAIChatRequest | 
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        try {
            ApiResponse<OpenAIChatResponse> response = apiInstance.createOpenAIChatCompletionWithHttpInfo(openAIChatRequest, idempotencyKey);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createOpenAIChatCompletion");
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
| **openAIChatRequest** | [**OpenAIChatRequest**](OpenAIChatRequest.md)|  | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |

### Return type

ApiResponse<[**OpenAIChatResponse**](OpenAIChatResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json, text/event-stream

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or that request is still running |  -  |
| **413** | The request is too large |  -  |
| **415** | Unsupported Media Type |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |


## createOpenAITranscription

> OpenAITranscription createOpenAITranscription(_file, model, idempotencyKey, language, prompt, temperature, responseFormat)

Transcribe audio (OpenAI format)

Turn an audio file into text; the answer has the text. For long files, **Transcribe audio** can work in the background. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        File _file = new File("/path/to/file"); // File | The audio file. Size and length are limited by your account.
        String model = "model_example"; // String | 
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        String language = "language_example"; // String | 
        String prompt = "prompt_example"; // String | 
        BigDecimal temperature = new BigDecimal(78); // BigDecimal | 
        String responseFormat = "json"; // String | 
        try {
            OpenAITranscription result = apiInstance.createOpenAITranscription(_file, model, idempotencyKey, language, prompt, temperature, responseFormat);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createOpenAITranscription");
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
| **_file** | **File**| The audio file. Size and length are limited by your account. | |
| **model** | **String**|  | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |
| **language** | **String**|  | [optional] |
| **prompt** | **String**|  | [optional] |
| **temperature** | **BigDecimal**|  | [optional] |
| **responseFormat** | **String**|  | [optional] [default to json] [enum: json, text, verbose_json] |

### Return type

[**OpenAITranscription**](OpenAITranscription.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
- **Accept**: application/json, text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or that request is still running |  -  |
| **413** | The request is too large |  -  |
| **415** | Unsupported Media Type |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |

## createOpenAITranscriptionWithHttpInfo

> ApiResponse<OpenAITranscription> createOpenAITranscriptionWithHttpInfo(_file, model, idempotencyKey, language, prompt, temperature, responseFormat)

Transcribe audio (OpenAI format)

Turn an audio file into text; the answer has the text. For long files, **Transcribe audio** can work in the background. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        File _file = new File("/path/to/file"); // File | The audio file. Size and length are limited by your account.
        String model = "model_example"; // String | 
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        String language = "language_example"; // String | 
        String prompt = "prompt_example"; // String | 
        BigDecimal temperature = new BigDecimal(78); // BigDecimal | 
        String responseFormat = "json"; // String | 
        try {
            ApiResponse<OpenAITranscription> response = apiInstance.createOpenAITranscriptionWithHttpInfo(_file, model, idempotencyKey, language, prompt, temperature, responseFormat);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#createOpenAITranscription");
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
| **_file** | **File**| The audio file. Size and length are limited by your account. | |
| **model** | **String**|  | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |
| **language** | **String**|  | [optional] |
| **prompt** | **String**|  | [optional] |
| **temperature** | **BigDecimal**|  | [optional] |
| **responseFormat** | **String**|  | [optional] [default to json] [enum: json, text, verbose_json] |

### Return type

ApiResponse<[**OpenAITranscription**](OpenAITranscription.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: multipart/form-data
- **Accept**: application/json, text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | The request is not valid |  -  |
| **401** | Missing or invalid API key |  -  |
| **402** | Balance not available |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **409** | The Idempotency-Key was used for a different request, or that request is still running |  -  |
| **413** | The request is too large |  -  |
| **415** | Unsupported Media Type |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **502** | The request failed |  -  |
| **503** | The service is not available; try again later |  -  |


## createTranscription

> AIRequest createTranscription(_file, model, idempotencyKey, extraArgs, async)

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
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        File _file = new File("/path/to/file"); // File | The audio file. Size and length are limited by your account.
        String model = "model_example"; // String | A model enabled for your account.
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        String extraArgs = "extraArgs_example"; // String | Optional JSON text with `language`, `prompt` or `temperature`.
        String async = "true"; // String | `false`: wait for the result.
        try {
            AIRequest result = apiInstance.createTranscription(_file, model, idempotencyKey, extraArgs, async);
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
| **_file** | **File**| The audio file. Size and length are limited by your account. | |
| **model** | **String**| A model enabled for your account. | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |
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

> ApiResponse<AIRequest> createTranscriptionWithHttpInfo(_file, model, idempotencyKey, extraArgs, async)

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
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        File _file = new File("/path/to/file"); // File | The audio file. Size and length are limited by your account.
        String model = "model_example"; // String | A model enabled for your account.
        String idempotencyKey = "order-1042-summary"; // String | Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once.
        String extraArgs = "extraArgs_example"; // String | Optional JSON text with `language`, `prompt` or `temperature`.
        String async = "true"; // String | `false`: wait for the result.
        try {
            ApiResponse<AIRequest> response = apiInstance.createTranscriptionWithHttpInfo(_file, model, idempotencyKey, extraArgs, async);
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
| **_file** | **File**| The audio file. Size and length are limited by your account. | |
| **model** | **String**| A model enabled for your account. | |
| **idempotencyKey** | **String**| Optional, 8 to 128 characters, different for each new request. A repeat with the same key gets the first answer and is charged once. | [optional] |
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


## getAIModel

> AIModel getAIModel(modelId)

Get a model (OpenAI format)

One model your account can use. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        String modelId = "modelId_example"; // String | 
        try {
            AIModel result = apiInstance.getAIModel(modelId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#getAIModel");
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
| **modelId** | **String**|  | |

### Return type

[**AIModel**](AIModel.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing or invalid API key |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **404** | The model does not exist or is not enabled for your account |  -  |
| **405** | Method Not Allowed |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **503** | The service is not available; try again later |  -  |

## getAIModelWithHttpInfo

> ApiResponse<AIModel> getAIModelWithHttpInfo(modelId)

Get a model (OpenAI format)

One model your account can use. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        String modelId = "modelId_example"; // String | 
        try {
            ApiResponse<AIModel> response = apiInstance.getAIModelWithHttpInfo(modelId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#getAIModel");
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
| **modelId** | **String**|  | |

### Return type

ApiResponse<[**AIModel**](AIModel.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing or invalid API key |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **404** | The model does not exist or is not enabled for your account |  -  |
| **405** | Method Not Allowed |  -  |
| **429** | A limit of your account or API key was reached |  -  |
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
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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


## listAIModels

> AIModelList listAIModels()

List models (OpenAI format)

The models your account can use now. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        try {
            AIModelList result = apiInstance.listAIModels();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#listAIModels");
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

[**AIModelList**](AIModelList.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing or invalid API key |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **503** | The service is not available; try again later |  -  |

## listAIModelsWithHttpInfo

> ApiResponse<AIModelList> listAIModelsWithHttpInfo()

List models (OpenAI format)

The models your account can use now. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.AIErrorResponse;
import com.parinfinity.model.AIModel;
import com.parinfinity.model.AIModelList;
import com.parinfinity.model.AIRequest;
import java.math.BigDecimal;
import com.parinfinity.model.ChatCompletionRequest;
import java.io.File;
import com.parinfinity.model.OpenAIChatRequest;
import com.parinfinity.model.OpenAIChatResponse;
import com.parinfinity.model.OpenAIErrorResponse;
import com.parinfinity.model.OpenAITranscription;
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
        try {
            ApiResponse<AIModelList> response = apiInstance.listAIModelsWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling AiApi#listAIModels");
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

ApiResponse<[**AIModelList**](AIModelList.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing or invalid API key |  -  |
| **403** | AI or the model is not enabled for your account, or the API key has no ai scope |  -  |
| **405** | Method Not Allowed |  -  |
| **429** | A limit of your account or API key was reached |  -  |
| **503** | The service is not available; try again later |  -  |

