

# CreateNumberOrderRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**packageId** | **String** |  |  |
|**categoryId** | **String** | The &#x60;category_id&#x60; of the package from &#x60;GET /inbound/packages/&#x60;, for a bundle \&quot;&lt;category id&gt;__&lt;plan&gt;\&quot;. |  |
|**quantity** | **BigDecimal** |  |  [optional] |
|**channels** | **BigDecimal** | Channels per number, at most the included plus the extra channels of the package (&#x60;max_channels&#x60; of a bundle). Leave it out or send &#x60;0&#x60; for the included channels; fewer than included also gives the included channels. More answers &#x60;403&#x60; with the allowed maximum.  |  [optional] |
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



