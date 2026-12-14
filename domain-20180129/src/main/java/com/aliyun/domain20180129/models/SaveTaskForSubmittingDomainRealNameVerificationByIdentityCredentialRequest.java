// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest extends TeaModel {
    /**
     * <p>The list of domain names.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyun.com,alibabacloud.com</p>
     */
    @NameInMap("DomainName")
    public java.util.List<String> domainName;

    /**
     * <p>The Base64-encoded image of the real-name verification material. The image must meet the following requirements:</p>
     * <ul>
     * <li>The image is in <strong>JPG</strong> or <strong>BMP</strong> format.</li>
     * <li>The size of the original image is <strong>55 KB to 1 MB</strong>.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>base64Img</p>
     */
    @NameInMap("IdentityCredential")
    public String identityCredential;

    /**
     * <p>The certificate number of the real-name verification material, such as the ID card number or Unified Social Credit Code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>000000000000000000</p>
     */
    @NameInMap("IdentityCredentialNo")
    public String identityCredentialNo;

    /**
     * <p>The type of the certificate used for real-name verification. Valid values:</p>
     * <ul>
     * <li><strong>SFZ</strong>: ID card.</li>
     * <li><strong>HZ</strong>: Passport.</li>
     * <li><strong>YYZZ</strong>: Business license.</li>
     * <li><strong>ORG</strong>: Organization code certificate.</li>
     * <li><strong>XYDM</strong>: Unified Social Credit Code certificate.</li>
     * <li><strong>TXZ</strong>: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
     * </ul>
     * <p>If the certificate you use is not listed above, refer to the <a href="https://help.aliyun.com/document_detail/72209.html">Certificate types supported for real-name verification</a> section to view the value of the corresponding certificate type.</p>
     * <blockquote>
     * <p>Make sure that the selected certificate type matches the certificate you provide.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SFZ</p>
     */
    @NameInMap("IdentityCredentialType")
    public String identityCredentialType;

    /**
     * <p>The language of the error message returned by the operation. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * <p>Default value: <strong>en</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The IP address of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("UserClientIp")
    public String userClientIp;

    public static SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest build(java.util.Map<String, ?> map) throws Exception {
        SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest self = new SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest();
        return TeaModel.build(map, self);
    }

    public SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest setDomainName(java.util.List<String> domainName) {
        this.domainName = domainName;
        return this;
    }
    public java.util.List<String> getDomainName() {
        return this.domainName;
    }

    public SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest setIdentityCredential(String identityCredential) {
        this.identityCredential = identityCredential;
        return this;
    }
    public String getIdentityCredential() {
        return this.identityCredential;
    }

    public SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest setIdentityCredentialNo(String identityCredentialNo) {
        this.identityCredentialNo = identityCredentialNo;
        return this;
    }
    public String getIdentityCredentialNo() {
        return this.identityCredentialNo;
    }

    public SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest setIdentityCredentialType(String identityCredentialType) {
        this.identityCredentialType = identityCredentialType;
        return this;
    }
    public String getIdentityCredentialType() {
        return this.identityCredentialType;
    }

    public SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SaveTaskForSubmittingDomainRealNameVerificationByIdentityCredentialRequest setUserClientIp(String userClientIp) {
        this.userClientIp = userClientIp;
        return this;
    }
    public String getUserClientIp() {
        return this.userClientIp;
    }

}
