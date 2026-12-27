

# OpenAIChatRequest

The chat request of OpenAI. A field or value that is not supported is refused with `400`, never ignored.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**model** | **String** | A model &#x60;id&#x60; of **List models (OpenAI format)**. |  |
|**messages** | [**List&lt;ChatMessage&gt;**](ChatMessage.md) |  |  |
|**maxTokens** | **Integer** | Most tokens the answer may have; &#x60;max_completion_tokens&#x60; is the same. The highest value is a limit of your account. |  [optional] |
|**maxCompletionTokens** | **Integer** |  |  [optional] |
|**stream** | **Boolean** | &#x60;true&#x60;: the answer comes in parts, as server-sent events that end with &#x60;data: [DONE]&#x60;. |  [optional] |
|**streamOptions** | [**OpenAIChatRequestStreamOptions**](OpenAIChatRequestStreamOptions.md) |  |  [optional] |
|**user** | **String** | Accepted, not used. |  [optional] |
|**temperature** | **BigDecimal** |  |  [optional] |
|**topP** | **BigDecimal** |  |  [optional] |
|**seed** | **Integer** |  |  [optional] |
|**stop** | **Object** | A text or a list of texts. |  [optional] |
|**tools** | **List&lt;Map&lt;String, Object&gt;&gt;** |  |  [optional] |
|**toolChoice** | **Object** | A text such as &#x60;auto&#x60;, or an object. |  [optional] |
|**responseFormat** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**frequencyPenalty** | **BigDecimal** |  |  [optional] |
|**presencePenalty** | **BigDecimal** |  |  [optional] |
|**parallelToolCalls** | **Boolean** |  |  [optional] |



