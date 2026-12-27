

# SendRcsMessageRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**from** | **String** | The ID of your RCS agent, with or without &#x60;@rbm.goog&#x60; |  |
|**to** | **String** | Number in international format |  |
|**messageType** | [**MessageTypeEnum**](#MessageTypeEnum) |  |  |
|**trafficType** | [**TrafficTypeEnum**](#TrafficTypeEnum) | Required, except for a template (then it replaces the template&#39;s own) |  [optional] |
|**ttl** | **Integer** | Seconds after which an undelivered message is taken back (6 seconds to 15 days). Without it Google keeps trying. |  [optional] |
|**message** | **String** |  |  [optional] |
|**mediaId** | **String** |  |  [optional] |
|**link** | **String** | Public link of the file |  [optional] |
|**thumbnail** | **String** | Public link of a small preview image (up to 100 kB) |  [optional] |
|**card** | [**RcsCard**](RcsCard.md) |  |  [optional] |
|**cards** | [**List&lt;RcsCard&gt;**](RcsCard.md) |  |  [optional] |
|**cardWidth** | [**CardWidthEnum**](#CardWidthEnum) | Only for &#x60;carousel&#x60; |  [optional] |
|**fit** | **Boolean** | For &#x60;card&#x60; (vertical) and &#x60;carousel&#x60;. &#x60;true&#x60; shows the whole image or video instead of cropping it. |  [optional] |
|**templateId** | **String** |  |  [optional] |
|**variables** | **List&lt;String&gt;** | The values for &#x60;{{1}}&#x60;, &#x60;{{2}}&#x60; and so on, in this order |  [optional] |
|**suggestions** | [**List&lt;RcsSuggestion&gt;**](RcsSuggestion.md) |  |  [optional] |



## Enum: MessageTypeEnum

| Name | Value |
|---- | -----|
| TEXT | &quot;text&quot; |
| FILE | &quot;file&quot; |
| CARD | &quot;card&quot; |
| CAROUSEL | &quot;carousel&quot; |
| TEMPLATE | &quot;template&quot; |



## Enum: TrafficTypeEnum

| Name | Value |
|---- | -----|
| AUTHENTICATION | &quot;authentication&quot; |
| TRANSACTION | &quot;transaction&quot; |
| PROMOTION | &quot;promotion&quot; |
| SERVICE_REQUEST | &quot;service_request&quot; |
| ACKNOWLEDGEMENT | &quot;acknowledgement&quot; |



## Enum: CardWidthEnum

| Name | Value |
|---- | -----|
| SMALL | &quot;small&quot; |
| MEDIUM | &quot;medium&quot; |



