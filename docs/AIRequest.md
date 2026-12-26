

# AIRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**requestId** | **String** |  |  |
|**model** | **String** |  |  |
|**state** | [**StateEnum**](#StateEnum) |  |  |
|**currency** | **String** |  |  |
|**reserved** | **String** | Amount reserved from your balance, as decimal text. |  |
|**charged** | **String** | Amount charged, as decimal text; null until it is settled. |  [optional] |
|**usage** | [**AIUsage**](AIUsage.md) |  |  [optional] |
|**result** | **Map&lt;String, Object&gt;** | The answer of the model: &#x60;choices&#x60; for a chat completion, &#x60;text&#x60; for a transcription, with &#x60;model&#x60; &#x3D; the model you asked for. Null until the request is completed. |  [optional] |
|**error** | **String** | A short text when the request failed. |  [optional] |



## Enum: StateEnum

| Name | Value |
|---- | -----|
| RESERVED | &quot;reserved&quot; |
| QUEUED | &quot;queued&quot; |
| PROCESSING | &quot;processing&quot; |
| COMPLETED | &quot;completed&quot; |
| FAILED | &quot;failed&quot; |
| CANCELLED | &quot;cancelled&quot; |
| PENDING_USAGE | &quot;pending_usage&quot; |
| PENDING_REVIEW | &quot;pending_review&quot; |
| AWAITING_FUNDS | &quot;awaiting_funds&quot; |



