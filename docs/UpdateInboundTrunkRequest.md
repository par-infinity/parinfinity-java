

# UpdateInboundTrunkRequest

Send only the fields to change, at least one. A field that is left out keeps its value.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**label** | **String** | 2 to 40 letters, numbers, spaces, _ . or -; unique in your account. |  [optional] |
|**destinations** | **List&lt;String&gt;** | 1 to 5 IPv4 addresses, each as \&quot;ip\&quot; or \&quot;ip:port\&quot; (5060 when no port is given). Calls are shared equally. Also accepted: one comma separated text, or objects with &#x60;ip&#x60; and &#x60;port&#x60;. |  [optional] |
|**transport** | [**TransportEnum**](#TransportEnum) |  |  [optional] |
|**strip** | **Integer** |  |  [optional] |
|**prefix** | **String** |  |  [optional] |
|**suffix** | **String** |  |  [optional] |



## Enum: TransportEnum

| Name | Value |
|---- | -----|
| UDP | &quot;udp&quot; |
| TCP | &quot;tcp&quot; |
| TLS | &quot;tls&quot; |



