

# VoiceCallRecord


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**detectedCallerid** | **String** | Caller number. Present on normalized current and legacy records. |  [optional] |
|**caller** | **String** | Caller number on records that have not been normalized. |  [optional] |
|**inCallee** | **String** | Called number. Present on normalized current and legacy records. |  [optional] |
|**callee** | **String** | Called number on records that have not been normalized. |  [optional] |
|**srcIp** | **String** | IP address on your side of the call. Empty when not known. |  [optional] |
|**clientIp** | **String** | Same as &#x60;src_ip&#x60; (legacy voice accounts only). |  [optional] |
|**codec** | **String** |  |  [optional] |
|**client** | **String** |  |  [optional] |
|**clientAccount** | **String** |  |  [optional] |
|**countryCode** | **String** |  |  [optional] |
|**areaCode** | **String** |  |  [optional] |
|**areacode** | **String** | Legacy form of &#x60;area_code&#x60;. |  [optional] |
|**country** | **String** |  |  [optional] |
|**startTime** | **OffsetDateTime** |  |  [optional] |
|**answerTime** | **OffsetDateTime** |  |  [optional] |
|**endTime** | **OffsetDateTime** |  |  [optional] |
|**callDuration** | **BigDecimal** |  |  [optional] |
|**clientChargedDuration** | **BigDecimal** |  |  [optional] |
|**clientCharges** | **Double** |  |  [optional] |
|**extension** | **String** |  |  [optional] |
|**failReason** | **Object** |  |  [optional] |
|**terminationReason** | **Object** |  |  [optional] |
|**hangupSide** | **String** |  |  [optional] |
|**direction** | [**DirectionEnum**](#DirectionEnum) |  |  [optional] |
|**callDirection** | **String** |  |  [optional] |
|**calleeType** | **Object** |  |  [optional] |
|**callId** | **String** | Switch call ID (current voice accounts). Use it with &#x60;GET /call/recording/{call_id}/&#x60; to download the call&#39;s recording.  |  [optional] |
|**recording** | **Boolean** | &#x60;true&#x60; if the call was recorded (an answered call on your PBX). Download it with &#x60;GET /call/recording/{call_id}/&#x60;; right after the call it may answer \&quot;Recording not ready yet\&quot; for a few seconds. Always &#x60;false&#x60; for legacy voice accounts.  |  [optional] |



## Enum: DirectionEnum

| Name | Value |
|---- | -----|
| IN | &quot;IN&quot; |
| OUT | &quot;OUT&quot; |



