

# ChatMessage


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**role** | [**RoleEnum**](#RoleEnum) |  |  |
|**content** | **Object** | Text, or a list of parts (text and, for some models, images). May be null only for an &#x60;assistant&#x60; message with &#x60;tool_calls&#x60;. |  [optional] |
|**toolCalls** | **List&lt;Map&lt;String, Object&gt;&gt;** |  |  [optional] |
|**toolCallId** | **String** | Required for the role &#x60;tool&#x60;. |  [optional] |



## Enum: RoleEnum

| Name | Value |
|---- | -----|
| SYSTEM | &quot;system&quot; |
| DEVELOPER | &quot;developer&quot; |
| USER | &quot;user&quot; |
| ASSISTANT | &quot;assistant&quot; |
| TOOL | &quot;tool&quot; |



