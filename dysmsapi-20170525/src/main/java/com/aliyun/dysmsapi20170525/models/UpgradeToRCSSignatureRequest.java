// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class UpgradeToRCSSignatureRequest extends TeaModel {
    /**
     * <p>The industry type number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Category")
    public Long category;

    /**
     * <p>The description. Must not contain double quotation marks, backslashes, or emoji.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Aliyun official Chatbot</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The latitude of the address location. Must be in numeric format with up to three decimal places.</p>
     * 
     * <strong>example:</strong>
     * <p>30.000</p>
     */
    @NameInMap("Latitude")
    public String latitude;

    /**
     * <p>The fileKey of the logo image. Obtain this value by uploading the image through the <a href="~~GetOSSInfoForUploadFile~~">GetOSSInfoForUploadFile</a> operation. The logo image must not exceed 50 KB in size and must be 400 × 400 pixels.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Logo")
    public String logo;

    /**
     * <p>The longitude of the address location. Must be in numeric format with up to three decimal places.</p>
     * 
     * <strong>example:</strong>
     * <p>120.000</p>
     */
    @NameInMap("Longitude")
    public String longitude;

    /**
     * <p>The office address. Must not contain square brackets in Chinese or English.</p>
     * 
     * <strong>example:</strong>
     * <p>No.XX, XX Road, Xihu District, Hangzhou</p>
     */
    @NameInMap("OfficeAddress")
    public String officeAddress;

    /**
     * <p>The service email address. Must not contain Chinese characters.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:service@example.com">service@example.com</a></p>
     */
    @NameInMap("ServiceEmail")
    public String serviceEmail;

    /**
     * <p>The service phone number. Must not contain Chinese characters.</p>
     * 
     * <strong>example:</strong>
     * <p>400-800-****</p>
     */
    @NameInMap("ServicePhone")
    public String servicePhone;

    /**
     * <p>The URL of the terms of service. Must start with <code>http://</code> or <code>https://</code>.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.example.com/terms">https://www.example.com/terms</a></p>
     */
    @NameInMap("ServiceTerms")
    public String serviceTerms;

    /**
     * <p>The URL of the service website. Must start with <code>http://</code> or <code>https://</code>.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.example.com">https://www.example.com</a></p>
     */
    @NameInMap("ServiceWebsite")
    public String serviceWebsite;

    /**
     * <p>The signature name. Must be an existing, available SMS signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static UpgradeToRCSSignatureRequest build(java.util.Map<String, ?> map) throws Exception {
        UpgradeToRCSSignatureRequest self = new UpgradeToRCSSignatureRequest();
        return TeaModel.build(map, self);
    }

    public UpgradeToRCSSignatureRequest setCategory(Long category) {
        this.category = category;
        return this;
    }
    public Long getCategory() {
        return this.category;
    }

    public UpgradeToRCSSignatureRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpgradeToRCSSignatureRequest setLatitude(String latitude) {
        this.latitude = latitude;
        return this;
    }
    public String getLatitude() {
        return this.latitude;
    }

    public UpgradeToRCSSignatureRequest setLogo(String logo) {
        this.logo = logo;
        return this;
    }
    public String getLogo() {
        return this.logo;
    }

    public UpgradeToRCSSignatureRequest setLongitude(String longitude) {
        this.longitude = longitude;
        return this;
    }
    public String getLongitude() {
        return this.longitude;
    }

    public UpgradeToRCSSignatureRequest setOfficeAddress(String officeAddress) {
        this.officeAddress = officeAddress;
        return this;
    }
    public String getOfficeAddress() {
        return this.officeAddress;
    }

    public UpgradeToRCSSignatureRequest setServiceEmail(String serviceEmail) {
        this.serviceEmail = serviceEmail;
        return this;
    }
    public String getServiceEmail() {
        return this.serviceEmail;
    }

    public UpgradeToRCSSignatureRequest setServicePhone(String servicePhone) {
        this.servicePhone = servicePhone;
        return this;
    }
    public String getServicePhone() {
        return this.servicePhone;
    }

    public UpgradeToRCSSignatureRequest setServiceTerms(String serviceTerms) {
        this.serviceTerms = serviceTerms;
        return this;
    }
    public String getServiceTerms() {
        return this.serviceTerms;
    }

    public UpgradeToRCSSignatureRequest setServiceWebsite(String serviceWebsite) {
        this.serviceWebsite = serviceWebsite;
        return this;
    }
    public String getServiceWebsite() {
        return this.serviceWebsite;
    }

    public UpgradeToRCSSignatureRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
