

# SmsSendBatch


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**from** | **String** | Approved sender ID or number. Leave it out to use the sender ID saved in the portal for the country of each number. |  [optional] |
|**senderByCountry** | **Boolean** | Optional. true: use the sender ID saved in the portal for the country of each number, and &#x60;from&#x60; for the other countries. |  [optional] |
|**phoneNumbers** | **List&lt;String&gt;** |  |  |
|**message** | **String** |  |  |
|**bindName** | **String** |  |  |
|**campaignName** | **String** |  |  |
|**peId** | **String** | Optional. Send pe_id and template_id together. |  [optional] |
|**templateId** | **String** | Optional. Send pe_id and template_id together. |  [optional] |



