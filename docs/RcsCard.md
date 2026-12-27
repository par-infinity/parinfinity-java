

# RcsCard

Needs at least a title, a description or a file

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**title** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**mediaId** | **String** | A file of your Media Center (instead of &#x60;link&#x60;) |  [optional] |
|**link** | **String** | Public link of an image, GIF, video or PDF |  [optional] |
|**thumbnail** | **String** |  |  [optional] |
|**altText** | **String** | Describes the image or video for screen readers |  [optional] |
|**height** | [**HeightEnum**](#HeightEnum) |  |  [optional] |
|**orientation** | [**OrientationEnum**](#OrientationEnum) | Only for &#x60;card&#x60; |  [optional] |
|**imageSide** | [**ImageSideEnum**](#ImageSideEnum) | Only for a horizontal card |  [optional] |
|**suggestions** | [**List&lt;RcsSuggestion&gt;**](RcsSuggestion.md) |  |  [optional] |



## Enum: HeightEnum

| Name | Value |
|---- | -----|
| SHORT | &quot;short&quot; |
| MEDIUM | &quot;medium&quot; |
| TALL | &quot;tall&quot; |



## Enum: OrientationEnum

| Name | Value |
|---- | -----|
| VERTICAL | &quot;vertical&quot; |
| HORIZONTAL | &quot;horizontal&quot; |



## Enum: ImageSideEnum

| Name | Value |
|---- | -----|
| LEFT | &quot;left&quot; |
| RIGHT | &quot;right&quot; |



