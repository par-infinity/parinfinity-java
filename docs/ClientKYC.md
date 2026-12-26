

# ClientKYC

An `individual` KYC has no company fields; a `business` KYC has no `personal_tax_id`, `passport_number` and `country_residence`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | For both Business and Individual |  [optional] |
|**kycType** | [**KycTypeEnum**](#KycTypeEnum) | For both Business and Individual |  [optional] |
|**dateSubmitted** | **String** | For both Business and Individual |  [optional] |
|**expiryDate** | **String** | For both Business and Individual |  [optional] |
|**firstName** | **String** | For both Business and Individual |  [optional] |
|**lastName** | **String** | For both Business and Individual |  [optional] |
|**phoneNumber** | **String** | For both Business and Individual |  [optional] |
|**emailId** | **String** | For both Business and Individual |  [optional] |
|**personalTaxId** | **String** | For Individual |  [optional] |
|**passportNumber** | **String** | For Individual |  [optional] |
|**countryResidence** | **String** | For both Business and Individual |  [optional] |
|**birthPlace** | **String** | For both Business and Individual |  [optional] |
|**dateOfBirth** | **String** | For both Business and Individual |  [optional] |
|**companyName** | **String** | For business |  [optional] |
|**registrationNumber** | **String** | For business |  [optional] |
|**taxNumber** | **String** | For business |  [optional] |
|**countryOfIncorporation** | **String** | For business |  [optional] |
|**companyWebsite** | **String** | For business |  [optional] |
|**companyAddress** | **String** | For business |  [optional] |
|**description** | **String** | For business |  [optional] |
|**nationalIdNumber** | **String** | For business |  [optional] |
|**status** | **String** | For both Business and Individual |  [optional] |
|**taxId** | **String** | Business only. |  [optional] |
|**docs** | [**List&lt;KYCDocument&gt;**](KYCDocument.md) | The uploaded documents. |  [optional] |



## Enum: KycTypeEnum

| Name | Value |
|---- | -----|
| BUSINESS | &quot;business&quot; |
| INDIVIDUAL | &quot;individual&quot; |



