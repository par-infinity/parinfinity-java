

# InboundTrunk


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**trunkId** | **String** |  |  [optional] |
|**label** | **String** |  |  [optional] |
|**destinations** | [**List&lt;InboundTrunkDestination&gt;**](InboundTrunkDestination.md) |  |  [optional] |
|**transport** | [**TransportEnum**](#TransportEnum) |  |  [optional] |
|**strip** | **Integer** | Leading digits removed from the called number (0-10). |  [optional] |
|**prefix** | **String** | Digits added before the called number (up to 10 of 0-9 + |  [optional] |
|**suffix** | **String** | Digits added after the called number. |  [optional] |
|**rewriteApplied** | **Boolean** | false while the transport / strip / prefix / suffix are saved but not yet applied by our switch (calls then go over UDP with the number unchanged). |  [optional] |
|**numbers** | **Integer** | Numbers forwarding to this trunk. |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |
|**updatedAt** | **OffsetDateTime** |  |  [optional] |



## Enum: TransportEnum

| Name | Value |
|---- | -----|
| UDP | &quot;udp&quot; |
| TCP | &quot;tcp&quot; |
| TLS | &quot;tls&quot; |



