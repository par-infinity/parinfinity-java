

# NumberPackageCategory


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**categoryId** | **String** | ID to order with. A category ID (a UUID), or for a bundle \&quot;&lt;category id&gt;__&lt;plan&gt;\&quot;, for example fc817204-79ee-4af1-b69c-1eccd8ec3935__starter_line. |  |
|**nrc** | **Float** |  |  |
|**mrc** | **Float** |  |  |
|**landlineVoiceFee** | **Float** |  |  |
|**mobileVoiceFee** | **Float** |  |  |
|**initialPulse** | **Integer** |  |  |
|**incrementalPulse** | **Integer** |  |  |
|**smsFee** | **Float** | Only when &#x60;sms_out&#x60; is true. |  [optional] |
|**defaultChannels** | **Integer** |  |  |
|**voiceIn** | **Boolean** |  |  |
|**voiceOut** | **Boolean** |  |  |
|**smsIn** | **Boolean** |  |  |
|**smsOut** | **Boolean** |  |  |
|**fax** | **Boolean** |  |  |
|**emergency** | **Boolean** |  |  |
|**pstn** | **Boolean** |  |  |
|**documentType** | **String** |  |  |
|**documents** | **List&lt;String&gt;** |  |  |
|**deliveryTime** | **Integer** |  |  |
|**contractPeriod** | **Integer** |  |  |
|**bundle** | **String** | Name of the bundle. This field and the ones below are sent only for bundles, whose category_id is \&quot;&lt;category id&gt;__&lt;plan&gt;\&quot;. |  [optional] |
|**includedMinutes** | **Integer** | Inbound minutes included per month. |  [optional] |
|**overagePerMinute** | **Float** | Price per extra minute after the included minutes, for callers in the number&#39;s own country. |  [optional] |
|**callerCountryRates** | [**List&lt;CallerCountryRate&gt;**](CallerCountryRate.md) | Rates per extra minute, after the included minutes, for callers from other countries than the number&#39;s own, lowest rate first. Callers in the number&#39;s own country pay overage_per_minute, and so do callers from a country that is not listed when no entry holds \&quot;other\&quot;. An empty list means that every caller pays overage_per_minute. |  [optional] |
|**afterMinutes** | [**AfterMinutesEnum**](#AfterMinutesEnum) | What happens when the included minutes are used up. \&quot;connect\&quot; &#x3D; calls go on at the extra-minute rate; \&quot;block\&quot; &#x3D; new calls are rejected until the renewal. |  [optional] |
|**minimumTermMonths** | **Integer** | Minimum term in full months, paid in advance. |  [optional] |
|**billing** | **String** | Bundles are billed by calendar month. |  [optional] |
|**renewalDay** | **Integer** | Day of the month on which the bundle and its minutes renew. |  [optional] |
|**firstInvoice** | **String** | What the first invoice covers. Charges count from the day the number is assigned; a difference to the day of the order is corrected on the balance. |  [optional] |
|**includedChannels** | **Integer** |  |  [optional] |
|**maxChannels** | **Integer** |  |  [optional] |
|**upgradeable** | **Boolean** | Whether extra channels can be added. |  [optional] |
|**extraChannelNrc** | **Float** | One-time price per extra channel; null when channels cannot be added. |  [optional] |
|**extraChannelMrc** | **Float** | Monthly price per extra channel; null when channels cannot be added. |  [optional] |
|**includedFeatures** | **List&lt;String&gt;** |  |  [optional] |



## Enum: AfterMinutesEnum

| Name | Value |
|---- | -----|
| CONNECT | &quot;connect&quot; |
| BLOCK | &quot;block&quot; |



