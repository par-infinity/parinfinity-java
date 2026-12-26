

# SendEmailRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**from** | **String** | A mailbox of your account. |  |
|**to** | **List&lt;String&gt;** | Main recipients. &#x60;to&#x60;, &#x60;cc&#x60; and &#x60;bcc&#x60; together may have at most 20 addresses. |  |
|**cc** | **List&lt;String&gt;** | Optional. Copy recipients, visible to everyone who gets the email. |  [optional] |
|**bcc** | **List&lt;String&gt;** | Optional. Copy recipients the others do not see. |  [optional] |
|**subject** | **String** |  |  [optional] |
|**message** | **String** | The body of the email, as plain text or HTML (see &#x60;message_type&#x60;). |  |
|**messageType** | [**MessageTypeEnum**](#MessageTypeEnum) | &#x60;text&#x60;: &#x60;message&#x60; is sent as plain text. &#x60;html&#x60;: &#x60;message&#x60; is sent as HTML. |  |
|**attachments** | **List&lt;String&gt;** | Media Center IDs or &#x60;https://&#x60; links. |  [optional] |
|**fileNames** | **List&lt;String&gt;** | Optional. One name for each attachment, in the same order. |  [optional] |



## Enum: MessageTypeEnum

| Name | Value |
|---- | -----|
| TEXT | &quot;text&quot; |
| HTML | &quot;html&quot; |



