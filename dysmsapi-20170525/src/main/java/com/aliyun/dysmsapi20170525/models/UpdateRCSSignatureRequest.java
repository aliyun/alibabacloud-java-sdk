// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class UpdateRCSSignatureRequest extends TeaModel {
    /**
     * <p>The industry type code. Valid values:</p>
     * <ul>
     * <li>01: Agriculture, forestry, animal husbandry, and fishery.</li>
     * <li>02: Mining.</li>
     * <li>03: Manufacturing.</li>
     * <li>04: Production and supply of electricity, gas, and water.</li>
     * <li>05: Construction.</li>
     * <li>06: Transportation, storage, and postal services.</li>
     * <li>07: Information transmission, software, and information technology services.</li>
     * <li>08: Wholesale and retail.</li>
     * <li>09: Accommodation and catering.</li>
     * <li>10: Finance.</li>
     * <li>11: Real estate.</li>
     * <li>12: Leasing and business services.</li>
     * <li>13: Scientific research and technology services.</li>
     * <li>14: Water conservancy, environment, and public facilities management.</li>
     * <li>15: Residential services, repairs, and other services.</li>
     * <li>16: Education.</li>
     * <li>17: Health, social security, and social welfare.</li>
     * <li>18: Culture, sports, and entertainment.</li>
     * <li>19: Public administration and social organizations.</li>
     * <li>20: International organizations.</li>
     * <li>21: National defense.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>01</p>
     */
    @NameInMap("Category")
    public Long category;

    /**
     * <p>The description. English double quotation marks, backslashes, and emoji characters are not allowed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Aliyun official Chatbot</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The latitude of the address location. The value must be in numeric format with up to three decimal places.</p>
     * 
     * <strong>example:</strong>
     * <p>30.000</p>
     */
    @NameInMap("Latitude")
    public String latitude;

    /**
     * <p>The fileKey of the logo image.</p>
     * <ul>
     * <li><p>Call the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation to retrieve OSS configuration information. Set the BusinessType parameter to fcMediasms, upload the image to OSS, and then obtain the fileKey. For more information, see <a href="https://www.alibabacloud.com/help/en/sms/upload-files-through-oss">Upload files through OSS</a>.</p>
     * </li>
     * <li><p>The logo image must not exceed 50 KB in size and must be 400 × 400 pixels.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Logo")
    public String logo;

    /**
     * <p>The longitude of the address location. The value must be in numeric format with up to three decimal places.</p>
     * 
     * <strong>example:</strong>
     * <p>120.000</p>
     */
    @NameInMap("Longitude")
    public String longitude;

    /**
     * <p>The office address. Chinese or English square brackets are not allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>No.XX, XX Road, Xihu District, Hangzhou</p>
     */
    @NameInMap("OfficeAddress")
    public String officeAddress;

    /**
     * <p>The service email address. Chinese characters are not allowed.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:service@example.com">service@example.com</a></p>
     */
    @NameInMap("ServiceEmail")
    public String serviceEmail;

    /**
     * <p>The service phone number. Chinese characters are not allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>400-800-****</p>
     */
    @NameInMap("ServicePhone")
    public String servicePhone;

    /**
     * <p>The URL of the terms of service. The value must start with http:// or https://.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.example.com/terms">https://www.example.com/terms</a></p>
     */
    @NameInMap("ServiceTerms")
    public String serviceTerms;

    /**
     * <p>The URL of the service website. The value must start with http:// or https://.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.example.com">https://www.example.com</a></p>
     */
    @NameInMap("ServiceWebsite")
    public String serviceWebsite;

    /**
     * <p>The signature name. The signature name cannot be modified. It is used only to locate the 5G signature to edit. The value must be an existing, active text SMS signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static UpdateRCSSignatureRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateRCSSignatureRequest self = new UpdateRCSSignatureRequest();
        return TeaModel.build(map, self);
    }

    public UpdateRCSSignatureRequest setCategory(Long category) {
        this.category = category;
        return this;
    }
    public Long getCategory() {
        return this.category;
    }

    public UpdateRCSSignatureRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateRCSSignatureRequest setLatitude(String latitude) {
        this.latitude = latitude;
        return this;
    }
    public String getLatitude() {
        return this.latitude;
    }

    public UpdateRCSSignatureRequest setLogo(String logo) {
        this.logo = logo;
        return this;
    }
    public String getLogo() {
        return this.logo;
    }

    public UpdateRCSSignatureRequest setLongitude(String longitude) {
        this.longitude = longitude;
        return this;
    }
    public String getLongitude() {
        return this.longitude;
    }

    public UpdateRCSSignatureRequest setOfficeAddress(String officeAddress) {
        this.officeAddress = officeAddress;
        return this;
    }
    public String getOfficeAddress() {
        return this.officeAddress;
    }

    public UpdateRCSSignatureRequest setServiceEmail(String serviceEmail) {
        this.serviceEmail = serviceEmail;
        return this;
    }
    public String getServiceEmail() {
        return this.serviceEmail;
    }

    public UpdateRCSSignatureRequest setServicePhone(String servicePhone) {
        this.servicePhone = servicePhone;
        return this;
    }
    public String getServicePhone() {
        return this.servicePhone;
    }

    public UpdateRCSSignatureRequest setServiceTerms(String serviceTerms) {
        this.serviceTerms = serviceTerms;
        return this;
    }
    public String getServiceTerms() {
        return this.serviceTerms;
    }

    public UpdateRCSSignatureRequest setServiceWebsite(String serviceWebsite) {
        this.serviceWebsite = serviceWebsite;
        return this;
    }
    public String getServiceWebsite() {
        return this.serviceWebsite;
    }

    public UpdateRCSSignatureRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
