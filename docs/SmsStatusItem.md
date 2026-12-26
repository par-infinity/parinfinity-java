

# SmsStatusItem


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**messageId** | **String** |  |  [optional] |
|**status** | **String** | &#x60;ESME_ROK&#x60; once the operator accepted the message; after the delivery receipt, the final result: &#x60;DELIVRD&#x60;, &#x60;UNDELIV&#x60;, &#x60;REJECTD&#x60;, &#x60;EXPIRED&#x60;, &#x60;DELETED&#x60; or &#x60;UNKNOWN&#x60; (also in &#x60;delivery_report.status&#x60;). Other &#x60;ESME_…&#x60; values: refused when submitted.  |  [optional] |
|**from** | **String** |  |  [optional] |
|**to** | **String** |  |  [optional] |
|**country** | **String** |  |  [optional] |
|**countryCode** | **String** |  |  [optional] |
|**messageCount** | **String** |  |  [optional] |
|**direction** | **String** |  |  [optional] |
|**sentAt** | **OffsetDateTime** |  |  [optional] |
|**deliveryReport** | [**SmsStatusItemDeliveryReport**](SmsStatusItemDeliveryReport.md) |  |  [optional] |



