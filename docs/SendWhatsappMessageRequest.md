

# SendWhatsappMessageRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**messageType** | [**MessageTypeEnum**](#MessageTypeEnum) |  |  |
|**from** | **String** | One of your WhatsApp numbers (&#x60;phone_number&#x60;). |  |
|**to** | **String** | The number to send to, with country code. |  |
|**message** | **String** | Text. Required for &#x60;text&#x60;. |  [optional] |
|**previewUrl** | **Boolean** | &#x60;text&#x60;: show a preview of a link in the text. |  [optional] |
|**longitude** | **String** | &#x60;location&#x60;, or a template with a location header. |  [optional] |
|**latitude** | **String** | &#x60;location&#x60;, or a template with a location header. |  [optional] |
|**locationName** | **String** |  |  [optional] |
|**locationAddress** | **String** |  |  [optional] |
|**mediaId** | **String** | ID of a WhatsApp media file saved in the portal. |  [optional] |
|**link** | **String** | &#x60;https://&#x60; link to the file, when you do not use &#x60;media_id&#x60;. |  [optional] |
|**filename** | **String** | File name shown for a document. |  [optional] |
|**templateId** | **String** | Required for &#x60;template&#x60;. |  [optional] |
|**headerVariable** | **String** |  |  [optional] |
|**bodyVariables** | **String** | Values of the template text, in order, separated by commas. For a template with named variables: in the order the names first appear in the text. |  [optional] |
|**urlVariable** | **String** |  |  [optional] |
|**interactiveId** | **String** | Required for &#x60;interactive&#x60;. |  [optional] |
|**repliedBy** | **String** | Optional. A name to store with the message. |  [optional] |



## Enum: MessageTypeEnum

| Name | Value |
|---- | -----|
| TEXT | &quot;text&quot; |
| LOCATION | &quot;location&quot; |
| IMAGE | &quot;image&quot; |
| VIDEO | &quot;video&quot; |
| DOCUMENT | &quot;document&quot; |
| AUDIO | &quot;audio&quot; |
| STICKER | &quot;sticker&quot; |
| TEMPLATE | &quot;template&quot; |
| INTERACTIVE | &quot;interactive&quot; |



