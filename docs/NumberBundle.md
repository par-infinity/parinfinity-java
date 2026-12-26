

# NumberBundle

Sent only for numbers bought as a bundle.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**key** | **String** |  |  [optional] |
|**name** | **String** |  |  [optional] |
|**categoryId** | **String** |  |  [optional] |
|**includedMinutes** | **Integer** |  |  [optional] |
|**monthlyMrc** | **Float** |  |  [optional] |
|**overagePerMinute** | **Float** | Price per extra minute after the included minutes, for callers in the number&#39;s own country. |  [optional] |
|**callerCountryRates** | [**List&lt;CallerCountryRate&gt;**](CallerCountryRate.md) | Rates per extra minute, after the included minutes, for callers from other countries than the number&#39;s own, lowest rate first. Callers in the number&#39;s own country pay overage_per_minute, and so do callers from a country that is not listed when no entry holds \&quot;other\&quot;. Fixed when the number was ordered; left out for numbers ordered before these rates were published. |  [optional] |
|**commitmentMonths** | **Integer** |  |  [optional] |
|**commitmentStart** | **String** |  |  [optional] |
|**commitmentEnd** | **String** |  |  [optional] |



