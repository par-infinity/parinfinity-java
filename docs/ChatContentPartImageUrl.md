

# ChatContentPartImageUrl

For `image_url`, only in a `user` message and only with models that accept images. At most 10 images per request.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**url** | **String** | An https URL, or a png, jpeg, webp or gif as a data URL (&#x60;data:image/png;base64,...&#x60;). |  |
|**detail** | [**DetailEnum**](#DetailEnum) |  |  [optional] |



## Enum: DetailEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| LOW | &quot;low&quot; |
| HIGH | &quot;high&quot; |



