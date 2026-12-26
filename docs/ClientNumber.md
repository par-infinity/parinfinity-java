

# ClientNumber


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**bundle** | [**NumberBundle**](NumberBundle.md) |  |  [optional] |
|**channels** | **BigDecimal** |  |  [optional] |
|**contractPeriod** | **BigDecimal** |  |  [optional] |
|**destinationId** | **String** |  |  [optional] |
|**emergency** | **Boolean** |  |  [optional] |
|**fax** | **Boolean** |  |  [optional] |
|**id** | **String** |  |  [optional] |
|**number** | **String** |  |  [optional] |
|**orderId** | **String** |  |  [optional] |
|**_package** | [**NumberPrice**](NumberPrice.md) |  |  [optional] |
|**pstn** | **Boolean** |  |  [optional] |
|**purchasedOn** | **String** |  |  [optional] |
|**renewalOn** | **String** |  |  [optional] |
|**smsIn** | **Boolean** |  |  [optional] |
|**smsOut** | **Boolean** |  |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**voiceForwardDestination** | **String** |  |  [optional] |
|**voiceForwardType** | [**VoiceForwardTypeEnum**](#VoiceForwardTypeEnum) |  |  [optional] |
|**voiceIn** | **Boolean** |  |  [optional] |
|**voiceOut** | **Boolean** |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ENABLED | &quot;enabled&quot; |
| DISABLED | &quot;disabled&quot; |
| BLOCKED | &quot;blocked&quot; |



## Enum: VoiceForwardTypeEnum

| Name | Value |
|---- | -----|
| EXTENSION | &quot;extension&quot; |
| FLOW | &quot;flow&quot; |
| RING_GROUP | &quot;ring_group&quot; |
| IVR | &quot;ivr&quot; |
| NUMBER | &quot;number&quot; |
| IP | &quot;ip&quot; |
| INBOUND_TRUNK | &quot;inbound_trunk&quot; |
| EMPTY | &quot;&quot; |



