

# CreateNumberOrderRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**packageId** | **String** |  |  |
|**categoryId** | **String** | The &#x60;category_id&#x60; of the package from &#x60;GET /inbound/packages/&#x60;, for a bundle \&quot;&lt;category id&gt;__&lt;plan&gt;\&quot;. |  |
|**quantity** | **BigDecimal** |  |  [optional] |
|**channels** | **BigDecimal** |  |  [optional] |
|**kycId** | **String** |  |  |
|**voiceForwardType** | [**VoiceForwardTypeEnum**](#VoiceForwardTypeEnum) | &#x60;inbound_trunk&#x60;: voice_forward_destination is the trunk_id of one of your inbound trunks (&#x60;ip&#x60; also accepts a trunk_id, or an IPv4 address). |  [optional] |
|**voiceForwardDestination** | **String** |  |  [optional] |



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



