# FlowApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**executeFlow**](FlowApi.md#executeFlow) | **POST** /flow/{flow_id}/ | Start a flow |
| [**executeFlowWithHttpInfo**](FlowApi.md#executeFlowWithHttpInfo) | **POST** /flow/{flow_id}/ | Start a flow |



## executeFlow

> ExecuteFlowResponse executeFlow(flowId, requestBody)

Start a flow

Start one of your flows. The JSON object you send becomes the flow&#39;s variables. The flow runs in the background: the answer says that it was started, not that it finished. The API key needs the **flow_builder** scope, and your main KYC must be completed.  A flow that is switched off answers &#x60;200&#x60; with &#x60;status&#x60; &#x60;disabled&#x60; and is not started. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ExecuteFlowResponse;
import java.util.*;
import com.parinfinity.api.FlowApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        FlowApi apiInstance = new FlowApi(defaultClient);
        String flowId = "flowId_example"; // String | The flow's ID: the last part of the URL shown in the flow builder
        Map<String, Object> requestBody = null; // Map<String, Object> | 
        try {
            ExecuteFlowResponse result = apiInstance.executeFlow(flowId, requestBody);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FlowApi#executeFlow");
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
| **flowId** | **String**| The flow&#39;s ID: the last part of the URL shown in the flow builder | |
| **requestBody** | [**Map&lt;String, Object&gt;**](Object.md)|  | |

### Return type

[**ExecuteFlowResponse**](ExecuteFlowResponse.md)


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

## executeFlowWithHttpInfo

> ApiResponse<ExecuteFlowResponse> executeFlowWithHttpInfo(flowId, requestBody)

Start a flow

Start one of your flows. The JSON object you send becomes the flow&#39;s variables. The flow runs in the background: the answer says that it was started, not that it finished. The API key needs the **flow_builder** scope, and your main KYC must be completed.  A flow that is switched off answers &#x60;200&#x60; with &#x60;status&#x60; &#x60;disabled&#x60; and is not started. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.ExecuteFlowResponse;
import java.util.*;
import com.parinfinity.api.FlowApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        FlowApi apiInstance = new FlowApi(defaultClient);
        String flowId = "flowId_example"; // String | The flow's ID: the last part of the URL shown in the flow builder
        Map<String, Object> requestBody = null; // Map<String, Object> | 
        try {
            ApiResponse<ExecuteFlowResponse> response = apiInstance.executeFlowWithHttpInfo(flowId, requestBody);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling FlowApi#executeFlow");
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
| **flowId** | **String**| The flow&#39;s ID: the last part of the URL shown in the flow builder | |
| **requestBody** | [**Map&lt;String, Object&gt;**](Object.md)|  | |

### Return type

ApiResponse<[**ExecuteFlowResponse**](ExecuteFlowResponse.md)>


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

