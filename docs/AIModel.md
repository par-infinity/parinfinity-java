

# AIModel


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The value for &#x60;model&#x60;. |  |
|**_object** | **String** |  |  |
|**created** | **Integer** |  |  |
|**ownedBy** | **String** |  |  |
|**name** | **String** | Name of the model. |  [optional] |
|**endpoints** | [**List&lt;EndpointsEnum&gt;**](#List&lt;EndpointsEnum&gt;) | Where the model can be used. |  [optional] |



## Enum: List&lt;EndpointsEnum&gt;

| Name | Value |
|---- | -----|
| CHAT_COMPLETIONS | &quot;chat/completions&quot; |
| AUDIO_TRANSCRIPTIONS | &quot;audio/transcriptions&quot; |



