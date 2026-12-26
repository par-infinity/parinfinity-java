

# SmsSendResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | **String** |  |  [optional] |
|**message** | **String** |  |  [optional] |
|**originationMessageId** | **Object** | The message ID. For a message longer than 159 characters, a list with one ID per joined SMS. |  [optional] |
|**otp** | **String** | Only when the message had &#x60;#OTP4#&#x60; or &#x60;#OTP6#&#x60;: the code that was sent. |  [optional] |



