

# ChatCompletionRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**model** | **String** | A model enabled for your account. |  |
|**messages** | [**List&lt;ChatMessage&gt;**](ChatMessage.md) | The conversation so far, oldest first. |  |
|**maxOutputTokens** | **Integer** | Most tokens the answer may have. The highest value is a limit of your account. |  [optional] |
|**stream** | **Boolean** | &#x60;true&#x60;: the answer comes in parts, as server-sent events. |  [optional] |
|**extraArgs** | [**ChatExtraArgs**](ChatExtraArgs.md) |  |  [optional] |



