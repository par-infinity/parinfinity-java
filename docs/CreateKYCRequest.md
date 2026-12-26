

# CreateKYCRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**kycType** | [**KycTypeEnum**](#KycTypeEnum) |  |  |
|**firstName** | **String** |  |  |
|**lastName** | **String** |  |  |
|**phoneNumber** | **String** |  |  |
|**emailId** | **String** |  |  |
|**personalTaxId** | **String** | Required for &#x60;individual&#x60;. |  [optional] |
|**passportNumber** | **String** | Required for &#x60;individual&#x60;. |  [optional] |
|**countryResidence** | **String** | Required for &#x60;individual&#x60;. Country name. |  [optional] |
|**birthPlace** | **String** | Country name. |  |
|**dateOfBirth** | **String** | YYYY-MM-DD |  |
|**companyName** | **String** | Required for &#x60;business&#x60;. |  [optional] |
|**registrationNumber** | **String** | Required for &#x60;business&#x60;. |  [optional] |
|**taxNumber** | **String** | Required for &#x60;business&#x60;. |  [optional] |
|**countryOfIncorporation** | **String** | Required for &#x60;business&#x60;. Country name. |  [optional] |
|**companyWebsite** | **String** | Optional, &#x60;business&#x60; only. |  [optional] |
|**companyAddress** | **String** | Required for &#x60;business&#x60;. |  [optional] |
|**description** | **String** | Optional, &#x60;business&#x60; only. |  [optional] |
|**taxId** | **String** | Required for &#x60;business&#x60;. |  [optional] |
|**nationalIdNumber** | **String** | Required for &#x60;business&#x60;. |  [optional] |



## Enum: KycTypeEnum

| Name | Value |
|---- | -----|
| BUSINESS | &quot;business&quot; |
| INDIVIDUAL | &quot;individual&quot; |



