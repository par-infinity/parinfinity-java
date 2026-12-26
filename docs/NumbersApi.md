# NumbersApi

All URIs are relative to *https://api.par-infinity.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**inboundCategories**](NumbersApi.md#inboundCategories) | **GET** /inbound/categories/ | Get Categories |
| [**inboundCategoriesWithHttpInfo**](NumbersApi.md#inboundCategoriesWithHttpInfo) | **GET** /inbound/categories/ | Get Categories |
| [**inboundCountries**](NumbersApi.md#inboundCountries) | **GET** /inbound/countries/ | Get Countries |
| [**inboundCountriesWithHttpInfo**](NumbersApi.md#inboundCountriesWithHttpInfo) | **GET** /inbound/countries/ | Get Countries |
| [**inboundCountry**](NumbersApi.md#inboundCountry) | **GET** /inbound/countries/{country_id}/ | Get Country |
| [**inboundCountryWithHttpInfo**](NumbersApi.md#inboundCountryWithHttpInfo) | **GET** /inbound/countries/{country_id}/ | Get Country |
| [**inboundDestination**](NumbersApi.md#inboundDestination) | **GET** /inbound/destinations/{destination_id}/ | Get Destination |
| [**inboundDestinationWithHttpInfo**](NumbersApi.md#inboundDestinationWithHttpInfo) | **GET** /inbound/destinations/{destination_id}/ | Get Destination |
| [**inboundDestinations**](NumbersApi.md#inboundDestinations) | **GET** /inbound/destinations/ | Get Destinations |
| [**inboundDestinationsWithHttpInfo**](NumbersApi.md#inboundDestinationsWithHttpInfo) | **GET** /inbound/destinations/ | Get Destinations |
| [**inboundNumber**](NumbersApi.md#inboundNumber) | **GET** /inbound/numbers/{number_id}/ | Get Number |
| [**inboundNumberWithHttpInfo**](NumbersApi.md#inboundNumberWithHttpInfo) | **GET** /inbound/numbers/{number_id}/ | Get Number |
| [**inboundNumberPatch**](NumbersApi.md#inboundNumberPatch) | **PATCH** /inbound/numbers/{number_id}/ | Update Number |
| [**inboundNumberPatchWithHttpInfo**](NumbersApi.md#inboundNumberPatchWithHttpInfo) | **PATCH** /inbound/numbers/{number_id}/ | Update Number |
| [**inboundNumberRelease**](NumbersApi.md#inboundNumberRelease) | **DELETE** /inbound/numbers/{number_id}/ | Release Number |
| [**inboundNumberReleaseWithHttpInfo**](NumbersApi.md#inboundNumberReleaseWithHttpInfo) | **DELETE** /inbound/numbers/{number_id}/ | Release Number |
| [**inboundNumbers**](NumbersApi.md#inboundNumbers) | **GET** /inbound/numbers/ | Get Numbers |
| [**inboundNumbersWithHttpInfo**](NumbersApi.md#inboundNumbersWithHttpInfo) | **GET** /inbound/numbers/ | Get Numbers |
| [**inboundOrder**](NumbersApi.md#inboundOrder) | **GET** /inbound/orders/{order_id}/ | Get Order |
| [**inboundOrderWithHttpInfo**](NumbersApi.md#inboundOrderWithHttpInfo) | **GET** /inbound/orders/{order_id}/ | Get Order |
| [**inboundOrders**](NumbersApi.md#inboundOrders) | **GET** /inbound/orders/ | Get Orders |
| [**inboundOrdersWithHttpInfo**](NumbersApi.md#inboundOrdersWithHttpInfo) | **GET** /inbound/orders/ | Get Orders |
| [**inboundPackage**](NumbersApi.md#inboundPackage) | **GET** /inbound/packages/{package_id}/ | Get Package |
| [**inboundPackageWithHttpInfo**](NumbersApi.md#inboundPackageWithHttpInfo) | **GET** /inbound/packages/{package_id}/ | Get Package |
| [**inboundPackages**](NumbersApi.md#inboundPackages) | **GET** /inbound/packages/ | Get Packages |
| [**inboundPackagesWithHttpInfo**](NumbersApi.md#inboundPackagesWithHttpInfo) | **GET** /inbound/packages/ | Get Packages |
| [**inboundTrunkCreate**](NumbersApi.md#inboundTrunkCreate) | **POST** /inbound/trunks/ | Create Inbound Trunk |
| [**inboundTrunkCreateWithHttpInfo**](NumbersApi.md#inboundTrunkCreateWithHttpInfo) | **POST** /inbound/trunks/ | Create Inbound Trunk |
| [**inboundTrunkDelete**](NumbersApi.md#inboundTrunkDelete) | **DELETE** /inbound/trunks/{trunk_id}/ | Delete Inbound Trunk |
| [**inboundTrunkDeleteWithHttpInfo**](NumbersApi.md#inboundTrunkDeleteWithHttpInfo) | **DELETE** /inbound/trunks/{trunk_id}/ | Delete Inbound Trunk |
| [**inboundTrunkGet**](NumbersApi.md#inboundTrunkGet) | **GET** /inbound/trunks/{trunk_id}/ | Get Inbound Trunk |
| [**inboundTrunkGetWithHttpInfo**](NumbersApi.md#inboundTrunkGetWithHttpInfo) | **GET** /inbound/trunks/{trunk_id}/ | Get Inbound Trunk |
| [**inboundTrunkUpdate**](NumbersApi.md#inboundTrunkUpdate) | **PATCH** /inbound/trunks/{trunk_id}/ | Update Inbound Trunk |
| [**inboundTrunkUpdateWithHttpInfo**](NumbersApi.md#inboundTrunkUpdateWithHttpInfo) | **PATCH** /inbound/trunks/{trunk_id}/ | Update Inbound Trunk |
| [**inboundTrunksList**](NumbersApi.md#inboundTrunksList) | **GET** /inbound/trunks/ | List Inbound Trunks |
| [**inboundTrunksListWithHttpInfo**](NumbersApi.md#inboundTrunksListWithHttpInfo) | **GET** /inbound/trunks/ | List Inbound Trunks |
| [**inboundTypes**](NumbersApi.md#inboundTypes) | **GET** /inbound/types/ | Get Types |
| [**inboundTypesWithHttpInfo**](NumbersApi.md#inboundTypesWithHttpInfo) | **GET** /inbound/types/ | Get Types |
| [**postInboundOrders**](NumbersApi.md#postInboundOrders) | **POST** /inbound/orders/ | Create Order |
| [**postInboundOrdersWithHttpInfo**](NumbersApi.md#postInboundOrdersWithHttpInfo) | **POST** /inbound/orders/ | Create Order |



## inboundCategories

> GetInboundCategories inboundCategories()

Get Categories

Returns Categories available for Numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            GetInboundCategories result = apiInstance.inboundCategories();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundCategories");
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

[**GetInboundCategories**](GetInboundCategories.md)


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

## inboundCategoriesWithHttpInfo

> ApiResponse<GetInboundCategories> inboundCategoriesWithHttpInfo()

Get Categories

Returns Categories available for Numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            ApiResponse<GetInboundCategories> response = apiInstance.inboundCategoriesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundCategories");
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

ApiResponse<[**GetInboundCategories**](GetInboundCategories.md)>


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


## inboundCountries

> GetInboundCountriesResponse inboundCountries()

Get Countries

Returns a list of countries where virtual numbers are available. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            GetInboundCountriesResponse result = apiInstance.inboundCountries();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundCountries");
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

[**GetInboundCountriesResponse**](GetInboundCountriesResponse.md)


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

## inboundCountriesWithHttpInfo

> ApiResponse<GetInboundCountriesResponse> inboundCountriesWithHttpInfo()

Get Countries

Returns a list of countries where virtual numbers are available. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            ApiResponse<GetInboundCountriesResponse> response = apiInstance.inboundCountriesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundCountries");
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

ApiResponse<[**GetInboundCountriesResponse**](GetInboundCountriesResponse.md)>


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


## inboundCountry

> GetInboundCountryResponse inboundCountry(countryId)

Get Country

Returns country information for the specified country id. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String countryId = "countryId_example"; // String | Unique ID of the country
        try {
            GetInboundCountryResponse result = apiInstance.inboundCountry(countryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundCountry");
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
| **countryId** | **String**| Unique ID of the country | |

### Return type

[**GetInboundCountryResponse**](GetInboundCountryResponse.md)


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

## inboundCountryWithHttpInfo

> ApiResponse<GetInboundCountryResponse> inboundCountryWithHttpInfo(countryId)

Get Country

Returns country information for the specified country id. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String countryId = "countryId_example"; // String | Unique ID of the country
        try {
            ApiResponse<GetInboundCountryResponse> response = apiInstance.inboundCountryWithHttpInfo(countryId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundCountry");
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
| **countryId** | **String**| Unique ID of the country | |

### Return type

ApiResponse<[**GetInboundCountryResponse**](GetInboundCountryResponse.md)>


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


## inboundDestination

> GetInboundDestination inboundDestination(destinationId)

Get Destination

Returns destination information for the specified destination id. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String destinationId = "destinationId_example"; // String | Unique ID of the destination
        try {
            GetInboundDestination result = apiInstance.inboundDestination(destinationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundDestination");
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
| **destinationId** | **String**| Unique ID of the destination | |

### Return type

[**GetInboundDestination**](GetInboundDestination.md)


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

## inboundDestinationWithHttpInfo

> ApiResponse<GetInboundDestination> inboundDestinationWithHttpInfo(destinationId)

Get Destination

Returns destination information for the specified destination id. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String destinationId = "destinationId_example"; // String | Unique ID of the destination
        try {
            ApiResponse<GetInboundDestination> response = apiInstance.inboundDestinationWithHttpInfo(destinationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundDestination");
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
| **destinationId** | **String**| Unique ID of the destination | |

### Return type

ApiResponse<[**GetInboundDestination**](GetInboundDestination.md)>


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


## inboundDestinations

> GetInboundDestinations inboundDestinations(pageNumber, pageSize, name, destinationType, countryId)

Get Destinations

Returns Destinations for Numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String name = "Aachen"; // String | Filter by destination name
        String destinationType = "toll_free"; // String | Filter by destination type
        String countryId = "98c0e625-a96a-495e-a4eb-da26d5e75a2c"; // String | Filter by country id
        try {
            GetInboundDestinations result = apiInstance.inboundDestinations(pageNumber, pageSize, name, destinationType, countryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundDestinations");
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
| **name** | **String**| Filter by destination name | [optional] |
| **destinationType** | **String**| Filter by destination type | [optional] |
| **countryId** | **String**| Filter by country id | [optional] |

### Return type

[**GetInboundDestinations**](GetInboundDestinations.md)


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

## inboundDestinationsWithHttpInfo

> ApiResponse<GetInboundDestinations> inboundDestinationsWithHttpInfo(pageNumber, pageSize, name, destinationType, countryId)

Get Destinations

Returns Destinations for Numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String name = "Aachen"; // String | Filter by destination name
        String destinationType = "toll_free"; // String | Filter by destination type
        String countryId = "98c0e625-a96a-495e-a4eb-da26d5e75a2c"; // String | Filter by country id
        try {
            ApiResponse<GetInboundDestinations> response = apiInstance.inboundDestinationsWithHttpInfo(pageNumber, pageSize, name, destinationType, countryId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundDestinations");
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
| **name** | **String**| Filter by destination name | [optional] |
| **destinationType** | **String**| Filter by destination type | [optional] |
| **countryId** | **String**| Filter by country id | [optional] |

### Return type

ApiResponse<[**GetInboundDestinations**](GetInboundDestinations.md)>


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


## inboundNumber

> GetInboundNumber inboundNumber(numberId)

Get Number

Get details of specific number. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String numberId = "numberId_example"; // String | Unique ID of the Number
        try {
            GetInboundNumber result = apiInstance.inboundNumber(numberId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumber");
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
| **numberId** | **String**| Unique ID of the Number | |

### Return type

[**GetInboundNumber**](GetInboundNumber.md)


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

## inboundNumberWithHttpInfo

> ApiResponse<GetInboundNumber> inboundNumberWithHttpInfo(numberId)

Get Number

Get details of specific number. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String numberId = "numberId_example"; // String | Unique ID of the Number
        try {
            ApiResponse<GetInboundNumber> response = apiInstance.inboundNumberWithHttpInfo(numberId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumber");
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
| **numberId** | **String**| Unique ID of the Number | |

### Return type

ApiResponse<[**GetInboundNumber**](GetInboundNumber.md)>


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


## inboundNumberPatch

> UpdateNumberResponse inboundNumberPatch(numberId, updateNumberRequest)

Update Number

Update where the number&#39;s incoming calls go. The change is applied to the call routing straight away, the same as saving the number on the Numbers page (office hours set on the page are kept; SMS routing and status are not changed).  - &#x60;extension&#x60;, &#x60;ring_group&#x60;, &#x60;ivr&#x60;: your PBX&#39;s extension number, ring group ID or IVR menu ID. - &#x60;number&#x60;: the number to forward calls to (digits only). - &#x60;inbound_trunk&#x60;: the &#x60;trunk_id&#x60; of one of your inbound trunks (&#x60;GET /inbound/trunks/&#x60;). - &#x60;ip&#x60;: the &#x60;trunk_id&#x60; of an inbound trunk, or (older form) an IPv4 address: an equivalent inbound trunk is then   created for it.  &#x60;flow&#x60; and an empty type are not accepted (&#x60;422&#x60;): calls must go to a destination. A number with office hours can only forward to &#x60;extension&#x60;, &#x60;ring_group&#x60;, &#x60;ivr&#x60; or &#x60;number&#x60;; turn the office hours off on the Numbers page first. A destination that cannot be used answers &#x60;422&#x60; with the reason. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String numberId = "numberId_example"; // String | Unique ID of the Number
        UpdateNumberRequest updateNumberRequest = new UpdateNumberRequest(); // UpdateNumberRequest | 
        try {
            UpdateNumberResponse result = apiInstance.inboundNumberPatch(numberId, updateNumberRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumberPatch");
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
| **numberId** | **String**| Unique ID of the Number | |
| **updateNumberRequest** | [**UpdateNumberRequest**](UpdateNumberRequest.md)|  | |

### Return type

[**UpdateNumberResponse**](UpdateNumberResponse.md)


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
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## inboundNumberPatchWithHttpInfo

> ApiResponse<UpdateNumberResponse> inboundNumberPatchWithHttpInfo(numberId, updateNumberRequest)

Update Number

Update where the number&#39;s incoming calls go. The change is applied to the call routing straight away, the same as saving the number on the Numbers page (office hours set on the page are kept; SMS routing and status are not changed).  - &#x60;extension&#x60;, &#x60;ring_group&#x60;, &#x60;ivr&#x60;: your PBX&#39;s extension number, ring group ID or IVR menu ID. - &#x60;number&#x60;: the number to forward calls to (digits only). - &#x60;inbound_trunk&#x60;: the &#x60;trunk_id&#x60; of one of your inbound trunks (&#x60;GET /inbound/trunks/&#x60;). - &#x60;ip&#x60;: the &#x60;trunk_id&#x60; of an inbound trunk, or (older form) an IPv4 address: an equivalent inbound trunk is then   created for it.  &#x60;flow&#x60; and an empty type are not accepted (&#x60;422&#x60;): calls must go to a destination. A number with office hours can only forward to &#x60;extension&#x60;, &#x60;ring_group&#x60;, &#x60;ivr&#x60; or &#x60;number&#x60;; turn the office hours off on the Numbers page first. A destination that cannot be used answers &#x60;422&#x60; with the reason. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String numberId = "numberId_example"; // String | Unique ID of the Number
        UpdateNumberRequest updateNumberRequest = new UpdateNumberRequest(); // UpdateNumberRequest | 
        try {
            ApiResponse<UpdateNumberResponse> response = apiInstance.inboundNumberPatchWithHttpInfo(numberId, updateNumberRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumberPatch");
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
| **numberId** | **String**| Unique ID of the Number | |
| **updateNumberRequest** | [**UpdateNumberRequest**](UpdateNumberRequest.md)|  | |

### Return type

ApiResponse<[**UpdateNumberResponse**](UpdateNumberResponse.md)>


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
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## inboundNumberRelease

> ReleaseNumberResponse inboundNumberRelease(numberId)

Release Number

Release a number from your account, the same as **Delete** on the portal&#39;s Numbers page: calls and SMS to it stop straight away, it is removed from your PBX and returned to stock, and a cancellation charge applies by your account&#39;s number policy (bundle numbers: none). This cannot be undone. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String numberId = "numberId_example"; // String | Unique ID of the Number
        try {
            ReleaseNumberResponse result = apiInstance.inboundNumberRelease(numberId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumberRelease");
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
| **numberId** | **String**| Unique ID of the Number | |

### Return type

[**ReleaseNumberResponse**](ReleaseNumberResponse.md)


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

## inboundNumberReleaseWithHttpInfo

> ApiResponse<ReleaseNumberResponse> inboundNumberReleaseWithHttpInfo(numberId)

Release Number

Release a number from your account, the same as **Delete** on the portal&#39;s Numbers page: calls and SMS to it stop straight away, it is removed from your PBX and returned to stock, and a cancellation charge applies by your account&#39;s number policy (bundle numbers: none). This cannot be undone. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String numberId = "numberId_example"; // String | Unique ID of the Number
        try {
            ApiResponse<ReleaseNumberResponse> response = apiInstance.inboundNumberReleaseWithHttpInfo(numberId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumberRelease");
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
| **numberId** | **String**| Unique ID of the Number | |

### Return type

ApiResponse<[**ReleaseNumberResponse**](ReleaseNumberResponse.md)>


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


## inboundNumbers

> GetInboundNumbers inboundNumbers(pageNumber, pageSize, destinationId)

Get Numbers

Get List of Numbers 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String destinationId = "destinationId_example"; // String | Filter by destination id
        try {
            GetInboundNumbers result = apiInstance.inboundNumbers(pageNumber, pageSize, destinationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumbers");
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
| **destinationId** | **String**| Filter by destination id | [optional] |

### Return type

[**GetInboundNumbers**](GetInboundNumbers.md)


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

## inboundNumbersWithHttpInfo

> ApiResponse<GetInboundNumbers> inboundNumbersWithHttpInfo(pageNumber, pageSize, destinationId)

Get Numbers

Get List of Numbers 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String destinationId = "destinationId_example"; // String | Filter by destination id
        try {
            ApiResponse<GetInboundNumbers> response = apiInstance.inboundNumbersWithHttpInfo(pageNumber, pageSize, destinationId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundNumbers");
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
| **destinationId** | **String**| Filter by destination id | [optional] |

### Return type

ApiResponse<[**GetInboundNumbers**](GetInboundNumbers.md)>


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


## inboundOrder

> GetInboundOrder inboundOrder(orderId)

Get Order

Get details of specific order. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String orderId = "orderId_example"; // String | Unique ID of the Order
        try {
            GetInboundOrder result = apiInstance.inboundOrder(orderId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundOrder");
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
| **orderId** | **String**| Unique ID of the Order | |

### Return type

[**GetInboundOrder**](GetInboundOrder.md)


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

## inboundOrderWithHttpInfo

> ApiResponse<GetInboundOrder> inboundOrderWithHttpInfo(orderId)

Get Order

Get details of specific order. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String orderId = "orderId_example"; // String | Unique ID of the Order
        try {
            ApiResponse<GetInboundOrder> response = apiInstance.inboundOrderWithHttpInfo(orderId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundOrder");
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
| **orderId** | **String**| Unique ID of the Order | |

### Return type

ApiResponse<[**GetInboundOrder**](GetInboundOrder.md)>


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


## inboundOrders

> GetInboundOrders inboundOrders(pageNumber, pageSize)

Get Orders

Get List of Orders 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        try {
            GetInboundOrders result = apiInstance.inboundOrders(pageNumber, pageSize);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundOrders");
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

[**GetInboundOrders**](GetInboundOrders.md)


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

## inboundOrdersWithHttpInfo

> ApiResponse<GetInboundOrders> inboundOrdersWithHttpInfo(pageNumber, pageSize)

Get Orders

Get List of Orders 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        try {
            ApiResponse<GetInboundOrders> response = apiInstance.inboundOrdersWithHttpInfo(pageNumber, pageSize);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundOrders");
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

ApiResponse<[**GetInboundOrders**](GetInboundOrders.md)>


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


## inboundPackage

> GetInboundPackage inboundPackage(packageId)

Get Package

Returns package information for the specified package id. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String packageId = "packageId_example"; // String | Unique ID of the package
        try {
            GetInboundPackage result = apiInstance.inboundPackage(packageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundPackage");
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
| **packageId** | **String**| Unique ID of the package | |

### Return type

[**GetInboundPackage**](GetInboundPackage.md)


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

## inboundPackageWithHttpInfo

> ApiResponse<GetInboundPackage> inboundPackageWithHttpInfo(packageId)

Get Package

Returns package information for the specified package id. An unknown ID answers &#x60;200&#x60; with an empty &#x60;data&#x60; object. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String packageId = "packageId_example"; // String | Unique ID of the package
        try {
            ApiResponse<GetInboundPackage> response = apiInstance.inboundPackageWithHttpInfo(packageId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundPackage");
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
| **packageId** | **String**| Unique ID of the package | |

### Return type

ApiResponse<[**GetInboundPackage**](GetInboundPackage.md)>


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


## inboundPackages

> GetInboundPackages inboundPackages(pageNumber, pageSize, destinationId, categoryId, countryId)

Get Packages

Get List of Inbound Number Packages 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String destinationId = "b48a8a9d-0c76-46f1-9348-c988953e51d8"; // String | Filter by destination id
        String categoryId = "235cd147-0cd7-454a-aff5-a5ce93196c38"; // String | Filter by category ID (a UUID from `GET /inbound/categories/`) or, when your account buys bundles, by one bundle: \"<category id>__<plan>\", as returned in `category_id`.
        String countryId = "98c0e625-a96a-495e-a4eb-da26d5e75a2c"; // String | Filter by country id
        try {
            GetInboundPackages result = apiInstance.inboundPackages(pageNumber, pageSize, destinationId, categoryId, countryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundPackages");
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
| **destinationId** | **String**| Filter by destination id | [optional] |
| **categoryId** | **String**| Filter by category ID (a UUID from &#x60;GET /inbound/categories/&#x60;) or, when your account buys bundles, by one bundle: \&quot;&lt;category id&gt;__&lt;plan&gt;\&quot;, as returned in &#x60;category_id&#x60;. | [optional] |
| **countryId** | **String**| Filter by country id | [optional] |

### Return type

[**GetInboundPackages**](GetInboundPackages.md)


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

## inboundPackagesWithHttpInfo

> ApiResponse<GetInboundPackages> inboundPackagesWithHttpInfo(pageNumber, pageSize, destinationId, categoryId, countryId)

Get Packages

Get List of Inbound Number Packages 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        Integer pageNumber = 1; // Integer | Page number, starting at 1
        Integer pageSize = 10; // Integer | Items per page
        String destinationId = "b48a8a9d-0c76-46f1-9348-c988953e51d8"; // String | Filter by destination id
        String categoryId = "235cd147-0cd7-454a-aff5-a5ce93196c38"; // String | Filter by category ID (a UUID from `GET /inbound/categories/`) or, when your account buys bundles, by one bundle: \"<category id>__<plan>\", as returned in `category_id`.
        String countryId = "98c0e625-a96a-495e-a4eb-da26d5e75a2c"; // String | Filter by country id
        try {
            ApiResponse<GetInboundPackages> response = apiInstance.inboundPackagesWithHttpInfo(pageNumber, pageSize, destinationId, categoryId, countryId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundPackages");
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
| **destinationId** | **String**| Filter by destination id | [optional] |
| **categoryId** | **String**| Filter by category ID (a UUID from &#x60;GET /inbound/categories/&#x60;) or, when your account buys bundles, by one bundle: \&quot;&lt;category id&gt;__&lt;plan&gt;\&quot;, as returned in &#x60;category_id&#x60;. | [optional] |
| **countryId** | **String**| Filter by country id | [optional] |

### Return type

ApiResponse<[**GetInboundPackages**](GetInboundPackages.md)>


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


## inboundTrunkCreate

> CreateInboundTrunkResponse inboundTrunkCreate(createInboundTrunkRequest)

Create Inbound Trunk

Create an inbound trunk. Then point numbers at it with &#x60;PATCH /inbound/numbers/{number_id}/&#x60; (&#x60;voice_forward_type&#x60;: &#x60;inbound_trunk&#x60;, &#x60;voice_forward_destination&#x60;: the &#x60;trunk_id&#x60;) or when ordering numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        CreateInboundTrunkRequest createInboundTrunkRequest = new CreateInboundTrunkRequest(); // CreateInboundTrunkRequest | 
        try {
            CreateInboundTrunkResponse result = apiInstance.inboundTrunkCreate(createInboundTrunkRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkCreate");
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
| **createInboundTrunkRequest** | [**CreateInboundTrunkRequest**](CreateInboundTrunkRequest.md)|  | |

### Return type

[**CreateInboundTrunkResponse**](CreateInboundTrunkResponse.md)


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## inboundTrunkCreateWithHttpInfo

> ApiResponse<CreateInboundTrunkResponse> inboundTrunkCreateWithHttpInfo(createInboundTrunkRequest)

Create Inbound Trunk

Create an inbound trunk. Then point numbers at it with &#x60;PATCH /inbound/numbers/{number_id}/&#x60; (&#x60;voice_forward_type&#x60;: &#x60;inbound_trunk&#x60;, &#x60;voice_forward_destination&#x60;: the &#x60;trunk_id&#x60;) or when ordering numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        CreateInboundTrunkRequest createInboundTrunkRequest = new CreateInboundTrunkRequest(); // CreateInboundTrunkRequest | 
        try {
            ApiResponse<CreateInboundTrunkResponse> response = apiInstance.inboundTrunkCreateWithHttpInfo(createInboundTrunkRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkCreate");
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
| **createInboundTrunkRequest** | [**CreateInboundTrunkRequest**](CreateInboundTrunkRequest.md)|  | |

### Return type

ApiResponse<[**CreateInboundTrunkResponse**](CreateInboundTrunkResponse.md)>


### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **405** | Method Not Allowed |  -  |
| **415** | Unsupported Media Type |  -  |
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## inboundTrunkDelete

> DeleteInboundTrunkResponse inboundTrunkDelete(trunkId)

Delete Inbound Trunk

Delete a trunk. Refused (&#x60;422&#x60;, with the numbers) while numbers forward to it: change their forwarding first. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String trunkId = "trunkId_example"; // String | 
        try {
            DeleteInboundTrunkResponse result = apiInstance.inboundTrunkDelete(trunkId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkDelete");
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
| **trunkId** | **String**|  | |

### Return type

[**DeleteInboundTrunkResponse**](DeleteInboundTrunkResponse.md)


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

## inboundTrunkDeleteWithHttpInfo

> ApiResponse<DeleteInboundTrunkResponse> inboundTrunkDeleteWithHttpInfo(trunkId)

Delete Inbound Trunk

Delete a trunk. Refused (&#x60;422&#x60;, with the numbers) while numbers forward to it: change their forwarding first. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String trunkId = "trunkId_example"; // String | 
        try {
            ApiResponse<DeleteInboundTrunkResponse> response = apiInstance.inboundTrunkDeleteWithHttpInfo(trunkId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkDelete");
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
| **trunkId** | **String**|  | |

### Return type

ApiResponse<[**DeleteInboundTrunkResponse**](DeleteInboundTrunkResponse.md)>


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


## inboundTrunkGet

> GetInboundTrunkResponse inboundTrunkGet(trunkId)

Get Inbound Trunk

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String trunkId = "trunkId_example"; // String | 
        try {
            GetInboundTrunkResponse result = apiInstance.inboundTrunkGet(trunkId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkGet");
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
| **trunkId** | **String**|  | |

### Return type

[**GetInboundTrunkResponse**](GetInboundTrunkResponse.md)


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

## inboundTrunkGetWithHttpInfo

> ApiResponse<GetInboundTrunkResponse> inboundTrunkGetWithHttpInfo(trunkId)

Get Inbound Trunk

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String trunkId = "trunkId_example"; // String | 
        try {
            ApiResponse<GetInboundTrunkResponse> response = apiInstance.inboundTrunkGetWithHttpInfo(trunkId);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkGet");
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
| **trunkId** | **String**|  | |

### Return type

ApiResponse<[**GetInboundTrunkResponse**](GetInboundTrunkResponse.md)>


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


## inboundTrunkUpdate

> UpdateInboundTrunkResponse inboundTrunkUpdate(trunkId, updateInboundTrunkRequest)

Update Inbound Trunk

Change a trunk. Send only the fields to change; the others are kept. Every number forwarding to the trunk is re-routed straight away (&#x60;numbers_updated&#x60;). 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String trunkId = "trunkId_example"; // String | 
        UpdateInboundTrunkRequest updateInboundTrunkRequest = new UpdateInboundTrunkRequest(); // UpdateInboundTrunkRequest | 
        try {
            UpdateInboundTrunkResponse result = apiInstance.inboundTrunkUpdate(trunkId, updateInboundTrunkRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkUpdate");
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
| **trunkId** | **String**|  | |
| **updateInboundTrunkRequest** | [**UpdateInboundTrunkRequest**](UpdateInboundTrunkRequest.md)|  | |

### Return type

[**UpdateInboundTrunkResponse**](UpdateInboundTrunkResponse.md)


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
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |

## inboundTrunkUpdateWithHttpInfo

> ApiResponse<UpdateInboundTrunkResponse> inboundTrunkUpdateWithHttpInfo(trunkId, updateInboundTrunkRequest)

Update Inbound Trunk

Change a trunk. Send only the fields to change; the others are kept. Every number forwarding to the trunk is re-routed straight away (&#x60;numbers_updated&#x60;). 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        String trunkId = "trunkId_example"; // String | 
        UpdateInboundTrunkRequest updateInboundTrunkRequest = new UpdateInboundTrunkRequest(); // UpdateInboundTrunkRequest | 
        try {
            ApiResponse<UpdateInboundTrunkResponse> response = apiInstance.inboundTrunkUpdateWithHttpInfo(trunkId, updateInboundTrunkRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunkUpdate");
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
| **trunkId** | **String**|  | |
| **updateInboundTrunkRequest** | [**UpdateInboundTrunkRequest**](UpdateInboundTrunkRequest.md)|  | |

### Return type

ApiResponse<[**UpdateInboundTrunkResponse**](UpdateInboundTrunkResponse.md)>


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
| **422** | Unprocessable Entity |  -  |
| **429** | Too Many Requests |  -  |
| **500** | Internal Server Error |  -  |


## inboundTrunksList

> ListInboundTrunksResponse inboundTrunksList()

List Inbound Trunks

Your inbound trunks: where we deliver calls to your numbers (your server&#39;s IPs, the transport and how the called number is rewritten). A number uses one when its &#x60;voice_forward_type&#x60; is &#x60;inbound_trunk&#x60; (or &#x60;ip&#x60;) and its &#x60;voice_forward_destination&#x60; is the &#x60;trunk_id&#x60;. The same trunks are on the portal under **Numbers → Inbound trunks**. Enterprise and Wholesale accounts; needs the *numbers* scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            ListInboundTrunksResponse result = apiInstance.inboundTrunksList();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunksList");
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

[**ListInboundTrunksResponse**](ListInboundTrunksResponse.md)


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

## inboundTrunksListWithHttpInfo

> ApiResponse<ListInboundTrunksResponse> inboundTrunksListWithHttpInfo()

List Inbound Trunks

Your inbound trunks: where we deliver calls to your numbers (your server&#39;s IPs, the transport and how the called number is rewritten). A number uses one when its &#x60;voice_forward_type&#x60; is &#x60;inbound_trunk&#x60; (or &#x60;ip&#x60;) and its &#x60;voice_forward_destination&#x60; is the &#x60;trunk_id&#x60;. The same trunks are on the portal under **Numbers → Inbound trunks**. Enterprise and Wholesale accounts; needs the *numbers* scope. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            ApiResponse<ListInboundTrunksResponse> response = apiInstance.inboundTrunksListWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTrunksList");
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

ApiResponse<[**ListInboundTrunksResponse**](ListInboundTrunksResponse.md)>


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


## inboundTypes

> GetInboundTypes inboundTypes()

Get Types

Returns Types available for Numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            GetInboundTypes result = apiInstance.inboundTypes();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTypes");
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

[**GetInboundTypes**](GetInboundTypes.md)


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

## inboundTypesWithHttpInfo

> ApiResponse<GetInboundTypes> inboundTypesWithHttpInfo()

Get Types

Returns Types available for Numbers. 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        try {
            ApiResponse<GetInboundTypes> response = apiInstance.inboundTypesWithHttpInfo();
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#inboundTypes");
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

ApiResponse<[**GetInboundTypes**](GetInboundTypes.md)>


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


## postInboundOrders

> PostInboundOrder postInboundOrders(createNumberOrderRequest)

Create Order

Create an Order 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        CreateNumberOrderRequest createNumberOrderRequest = new CreateNumberOrderRequest(); // CreateNumberOrderRequest | 
        try {
            PostInboundOrder result = apiInstance.postInboundOrders(createNumberOrderRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#postInboundOrders");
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
| **createNumberOrderRequest** | [**CreateNumberOrderRequest**](CreateNumberOrderRequest.md)|  | |

### Return type

[**PostInboundOrder**](PostInboundOrder.md)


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

## postInboundOrdersWithHttpInfo

> ApiResponse<PostInboundOrder> postInboundOrdersWithHttpInfo(createNumberOrderRequest)

Create Order

Create an Order 

### Example

```java
// Import classes:
import com.parinfinity.ApiClient;
import com.parinfinity.ApiException;
import com.parinfinity.ApiResponse;
import com.parinfinity.Configuration;
import com.parinfinity.auth.*;
import com.parinfinity.model.CreateInboundTrunkRequest;
import com.parinfinity.model.CreateInboundTrunkResponse;
import com.parinfinity.model.CreateNumberOrderRequest;
import com.parinfinity.model.DeleteInboundTrunkResponse;
import com.parinfinity.model.ErrorResponse;
import com.parinfinity.model.GetInboundCategories;
import com.parinfinity.model.GetInboundCountriesResponse;
import com.parinfinity.model.GetInboundCountryResponse;
import com.parinfinity.model.GetInboundDestination;
import com.parinfinity.model.GetInboundDestinations;
import com.parinfinity.model.GetInboundNumber;
import com.parinfinity.model.GetInboundNumbers;
import com.parinfinity.model.GetInboundOrder;
import com.parinfinity.model.GetInboundOrders;
import com.parinfinity.model.GetInboundPackage;
import com.parinfinity.model.GetInboundPackages;
import com.parinfinity.model.GetInboundTrunkResponse;
import com.parinfinity.model.GetInboundTypes;
import com.parinfinity.model.ListInboundTrunksResponse;
import com.parinfinity.model.PostInboundOrder;
import com.parinfinity.model.ReleaseNumberResponse;
import com.parinfinity.model.UpdateInboundTrunkRequest;
import com.parinfinity.model.UpdateInboundTrunkResponse;
import com.parinfinity.model.UpdateNumberRequest;
import com.parinfinity.model.UpdateNumberResponse;
import java.util.*;
import com.parinfinity.api.NumbersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.par-infinity.com/api/v1");
        
        // Configure API key authorization: ApiKeyAuth
        ApiKeyAuth ApiKeyAuth = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyAuth");
        ApiKeyAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyAuth.setApiKeyPrefix("Token");

        NumbersApi apiInstance = new NumbersApi(defaultClient);
        CreateNumberOrderRequest createNumberOrderRequest = new CreateNumberOrderRequest(); // CreateNumberOrderRequest | 
        try {
            ApiResponse<PostInboundOrder> response = apiInstance.postInboundOrdersWithHttpInfo(createNumberOrderRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling NumbersApi#postInboundOrders");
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
| **createNumberOrderRequest** | [**CreateNumberOrderRequest**](CreateNumberOrderRequest.md)|  | |

### Return type

ApiResponse<[**PostInboundOrder**](PostInboundOrder.md)>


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

