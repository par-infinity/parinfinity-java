# VoiceApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**callRecordings**](VoiceApi.md#callRecordings) | **GET** /call/recordings/ | List Call Recordings |
| [**callRecordingsWithHttpInfo**](VoiceApi.md#callRecordingsWithHttpInfo) | **GET** /call/recordings/ | List Call Recordings |
| [**getCallRecording**](VoiceApi.md#getCallRecording) | **GET** /call/recording/{call_id}/ | Download a call recording |
| [**getCallRecordingWithHttpInfo**](VoiceApi.md#getCallRecordingWithHttpInfo) | **GET** /call/recording/{call_id}/ | Download a call recording |
| [**makeVoiceCall**](VoiceApi.md#makeVoiceCall) | **POST** /voice/call/ | Make a Voice call |
| [**makeVoiceCallWithHttpInfo**](VoiceApi.md#makeVoiceCallWithHttpInfo) | **POST** /voice/call/ | Make a Voice call |



## callRecordings

> ListCallRecordingsResponse callRecordings(date, pageNumber, pageSize)

List Call Recordings

Your recorded calls of one UTC day, newest first (answered calls whose recording belongs to your account). Download one with &#x60;recording_path&#x60; (&#x60;GET /call/recording/{call_id}/?date&#x3D;...&#x60;). A call that ended in the last few minutes may be listed before its file is ready (the download then answers \&quot;Recording not ready yet\&quot;). 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.ListCallRecordingsResponse;
import com.parinfinity.model.MakeVoiceCallRequest;
import com.parinfinity.model.PostVoiceCall;
import java.util.*;
import com.parinfinity.api.VoiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        VoiceApi apiInstance = new VoiceApi(defaultClient);
        String date = "06-12-2026"; // String | UTC day, DD-MM-YYYY (default today).
        Integer pageNumber = 1; // Integer | 
        Integer pageSize = 10; // Integer | 
        try {
            ListCallRecordingsResponse result = apiInstance.callRecordings(date, pageNumber, pageSize);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VoiceApi#callRecordings");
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
| **date** | **String**| UTC day, DD-MM-YYYY (default today). | [optional] |
| **pageNumber** | **Integer**|  | [optional] [default to 1] |
| **pageSize** | **Integer**|  | [optional] [default to 10] |

### Return type

[**ListCallRecordingsResponse**](ListCallRecordingsResponse.md)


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

## callRecordingsWithHttpInfo

> ApiResponse<ListCallRecordingsResponse> callRecordingsWithHttpInfo(date, pageNumber, pageSize)

List Call Recordings

Your recorded calls of one UTC day, newest first (answered calls whose recording belongs to your account). Download one with &#x60;recording_path&#x60; (&#x60;GET /call/recording/{call_id}/?date&#x3D;...&#x60;). A call that ended in the last few minutes may be listed before its file is ready (the download then answers \&quot;Recording not ready yet\&quot;). 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.ListCallRecordingsResponse;
import com.parinfinity.model.MakeVoiceCallRequest;
import com.parinfinity.model.PostVoiceCall;
import java.util.*;
import com.parinfinity.api.VoiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        VoiceApi apiInstance = new VoiceApi(defaultClient);
        String date = "06-12-2026"; // String | UTC day, DD-MM-YYYY (default today).
        Integer pageNumber = 1; // Integer | 
        Integer pageSize = 10; // Integer | 
        try {
            ApiResponse<ListCallRecordingsResponse> response = apiInstance.callRecordingsWithHttpInfo(date, pageNumber, pageSize);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VoiceApi#callRecordings");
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
| **date** | **String**| UTC day, DD-MM-YYYY (default today). | [optional] |
| **pageNumber** | **Integer**|  | [optional] [default to 1] |
| **pageSize** | **Integer**|  | [optional] [default to 10] |

### Return type

ApiResponse<[**ListCallRecordingsResponse**](ListCallRecordingsResponse.md)>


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


## getCallRecording

> File getCallRecording(callId, date)

Download a call recording

Download the recording of one answered call on your PBX as an audio file, sent as an attachment. Recordings are MP3 (&#x60;audio/mpeg&#x60;) today, but the format may change: use the &#x60;Content-Type&#x60; header (and the file name&#39;s extension in &#x60;Content-Disposition&#x60;) to know the format. A successful answer always has an audio type (or &#x60;application/octet-stream&#x60;); errors are &#x60;application/json&#x60;.  &#x60;call_id&#x60; can be any of: - &#x60;call_id&#x60; from the &#x60;call_notification&#x60; webhook - &#x60;originate_call_id&#x60; returned by &#x60;POST /voice/call&#x60; - &#x60;call_id&#x60; from &#x60;GET /reports/voice&#x60;  The recording is uploaded a few seconds after the call ends. Until then (for up to 10 minutes after the call) the answer is &#x60;404&#x60; with the message &#x60;Recording not ready yet&#x60; and a &#x60;Retry-After&#x60; header (seconds): wait and try again. Only answered, recorded calls of your own account are found; every other case (no recording, not your call, removed after your recording retention period) answers &#x60;404&#x60; &#x60;Recording not found&#x60;.  Whether a call was recorded: &#x60;recording&#x60; in &#x60;GET /reports/voice&#x60; and in the &#x60;call_notification&#x60; hangup event.  Requires an API key with the &#x60;voice&#x60; scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.ListCallRecordingsResponse;
import com.parinfinity.model.MakeVoiceCallRequest;
import com.parinfinity.model.PostVoiceCall;
import java.util.*;
import com.parinfinity.api.VoiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        VoiceApi apiInstance = new VoiceApi(defaultClient);
        String callId = "7f00a920-7c0d-47c4-a0f7-d4bf45b7714f"; // String | Letters, digits and `@ . _ : + -`, 6 to 128 characters. A trailing `.mp3` is ignored.
        String date = "19-11-2026"; // String | The call's start day (UTC), `DD-MM-YYYY`; that day and the day before are searched. Without it, the last 3 days are searched. Send it for older calls. 
        try {
            File result = apiInstance.getCallRecording(callId, date);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VoiceApi#getCallRecording");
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
| **callId** | **String**| Letters, digits and &#x60;@ . _ : + -&#x60;, 6 to 128 characters. A trailing &#x60;.mp3&#x60; is ignored. | |
| **date** | **String**| The call&#39;s start day (UTC), &#x60;DD-MM-YYYY&#x60;; that day and the day before are searched. Without it, the last 3 days are searched. Send it for older calls.  | [optional] |

### Return type

[**File**](File.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: audio/mpeg, audio/wav, application/octet-stream, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The recording file. Recordings are MP3 today, but the format may change: read the &#x60;Content-Type&#x60; header (and the file name&#39;s extension) instead of assuming MP3. A successful answer always has an audio type (or &#x60;application/octet-stream&#x60; for an unknown format); every error answers &#x60;application/json&#x60;.  |  * Content-Type - The file&#39;s audio type, e.g. &#x60;audio/mpeg&#x60; (MP3) or &#x60;audio/wav&#x60; (WAV). <br>  * Content-Disposition - &#x60;attachment; filename&#x3D;&lt;start YYYYMMDD_HHMMSS&gt;_&lt;extension&gt;_&lt;caller&gt;_&lt;callee&gt;.&lt;file extension&gt;&#x60; <br>  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | &#x60;Recording not found&#x60;, or &#x60;Recording not ready yet&#x60; (the call ended moments ago and the file is still being uploaded; retry after the &#x60;Retry-After&#x60; seconds).  |  * Retry-After - Only with &#x60;Recording not ready yet&#x60;. Seconds to wait before trying again. <br>  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **503** | Service Unavailable |  -  |

## getCallRecordingWithHttpInfo

> ApiResponse<File> getCallRecordingWithHttpInfo(callId, date)

Download a call recording

Download the recording of one answered call on your PBX as an audio file, sent as an attachment. Recordings are MP3 (&#x60;audio/mpeg&#x60;) today, but the format may change: use the &#x60;Content-Type&#x60; header (and the file name&#39;s extension in &#x60;Content-Disposition&#x60;) to know the format. A successful answer always has an audio type (or &#x60;application/octet-stream&#x60;); errors are &#x60;application/json&#x60;.  &#x60;call_id&#x60; can be any of: - &#x60;call_id&#x60; from the &#x60;call_notification&#x60; webhook - &#x60;originate_call_id&#x60; returned by &#x60;POST /voice/call&#x60; - &#x60;call_id&#x60; from &#x60;GET /reports/voice&#x60;  The recording is uploaded a few seconds after the call ends. Until then (for up to 10 minutes after the call) the answer is &#x60;404&#x60; with the message &#x60;Recording not ready yet&#x60; and a &#x60;Retry-After&#x60; header (seconds): wait and try again. Only answered, recorded calls of your own account are found; every other case (no recording, not your call, removed after your recording retention period) answers &#x60;404&#x60; &#x60;Recording not found&#x60;.  Whether a call was recorded: &#x60;recording&#x60; in &#x60;GET /reports/voice&#x60; and in the &#x60;call_notification&#x60; hangup event.  Requires an API key with the &#x60;voice&#x60; scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.ListCallRecordingsResponse;
import com.parinfinity.model.MakeVoiceCallRequest;
import com.parinfinity.model.PostVoiceCall;
import java.util.*;
import com.parinfinity.api.VoiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        VoiceApi apiInstance = new VoiceApi(defaultClient);
        String callId = "7f00a920-7c0d-47c4-a0f7-d4bf45b7714f"; // String | Letters, digits and `@ . _ : + -`, 6 to 128 characters. A trailing `.mp3` is ignored.
        String date = "19-11-2026"; // String | The call's start day (UTC), `DD-MM-YYYY`; that day and the day before are searched. Without it, the last 3 days are searched. Send it for older calls. 
        try {
            ApiResponse<File> response = apiInstance.getCallRecordingWithHttpInfo(callId, date);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VoiceApi#getCallRecording");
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
| **callId** | **String**| Letters, digits and &#x60;@ . _ : + -&#x60;, 6 to 128 characters. A trailing &#x60;.mp3&#x60; is ignored. | |
| **date** | **String**| The call&#39;s start day (UTC), &#x60;DD-MM-YYYY&#x60;; that day and the day before are searched. Without it, the last 3 days are searched. Send it for older calls.  | [optional] |

### Return type

ApiResponse<[**File**](File.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: audio/mpeg, audio/wav, application/octet-stream, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The recording file. Recordings are MP3 today, but the format may change: read the &#x60;Content-Type&#x60; header (and the file name&#39;s extension) instead of assuming MP3. A successful answer always has an audio type (or &#x60;application/octet-stream&#x60; for an unknown format); every error answers &#x60;application/json&#x60;.  |  * Content-Type - The file&#39;s audio type, e.g. &#x60;audio/mpeg&#x60; (MP3) or &#x60;audio/wav&#x60; (WAV). <br>  * Content-Disposition - &#x60;attachment; filename&#x3D;&lt;start YYYYMMDD_HHMMSS&gt;_&lt;extension&gt;_&lt;caller&gt;_&lt;callee&gt;.&lt;file extension&gt;&#x60; <br>  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | &#x60;Recording not found&#x60;, or &#x60;Recording not ready yet&#x60; (the call ended moments ago and the file is still being uploaded; retry after the &#x60;Retry-After&#x60; seconds).  |  * Retry-After - Only with &#x60;Recording not ready yet&#x60;. Seconds to wait before trying again. <br>  |
| **405** | Method Not Allowed |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **503** | Service Unavailable |  -  |


## makeVoiceCall

> PostVoiceCall makeVoiceCall(makeVoiceCallRequest)

Make a Voice call

Start a voice call on any number in the world.  The response contains &#x60;originate_call_id&#x60;. It is also sent in the call&#39;s &#x60;call_notification&#x60; webhooks and can be used to download the recording with &#x60;GET /call/recording/{call_id}/&#x60;. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.ListCallRecordingsResponse;
import com.parinfinity.model.MakeVoiceCallRequest;
import com.parinfinity.model.PostVoiceCall;
import java.util.*;
import com.parinfinity.api.VoiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        VoiceApi apiInstance = new VoiceApi(defaultClient);
        MakeVoiceCallRequest makeVoiceCallRequest = new MakeVoiceCallRequest(); // MakeVoiceCallRequest | 
        try {
            PostVoiceCall result = apiInstance.makeVoiceCall(makeVoiceCallRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VoiceApi#makeVoiceCall");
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
| **makeVoiceCallRequest** | [**MakeVoiceCallRequest**](MakeVoiceCallRequest.md)|  | |

### Return type

[**PostVoiceCall**](PostVoiceCall.md)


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
| **402** | Payment Required |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |
| **502** | Bad Gateway |  -  |
| **503** | Service Unavailable |  -  |

## makeVoiceCallWithHttpInfo

> ApiResponse<PostVoiceCall> makeVoiceCallWithHttpInfo(makeVoiceCallRequest)

Make a Voice call

Start a voice call on any number in the world.  The response contains &#x60;originate_call_id&#x60;. It is also sent in the call&#39;s &#x60;call_notification&#x60; webhooks and can be used to download the recording with &#x60;GET /call/recording/{call_id}/&#x60;. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.ErrorResponse;
import java.io.File;
import com.parinfinity.model.ListCallRecordingsResponse;
import com.parinfinity.model.MakeVoiceCallRequest;
import com.parinfinity.model.PostVoiceCall;
import java.util.*;
import com.parinfinity.api.VoiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        VoiceApi apiInstance = new VoiceApi(defaultClient);
        MakeVoiceCallRequest makeVoiceCallRequest = new MakeVoiceCallRequest(); // MakeVoiceCallRequest | 
        try {
            ApiResponse<PostVoiceCall> response = apiInstance.makeVoiceCallWithHttpInfo(makeVoiceCallRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VoiceApi#makeVoiceCall");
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
| **makeVoiceCallRequest** | [**MakeVoiceCallRequest**](MakeVoiceCallRequest.md)|  | |

### Return type

ApiResponse<[**PostVoiceCall**](PostVoiceCall.md)>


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
| **402** | Payment Required |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |
| **502** | Bad Gateway |  -  |
| **503** | Service Unavailable |  -  |

