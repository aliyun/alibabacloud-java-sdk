// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateSmsAppIcpRecordRequest extends TeaModel {
    /**
     * <p>The ICP filing approval date. The format is YYYY-MM-DD.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-05-22</p>
     */
    @NameInMap("AppApprovalDate")
    public String appApprovalDate;

    /**
     * <p>The ICP filing/license number. The length cannot exceed 15 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>浙B2-20080101</p>
     */
    @NameInMap("AppIcpLicenseNumber")
    public String appIcpLicenseNumber;

    /**
     * <p>The fileKey of the APP-ICP filing details screenshot.</p>
     * <ol>
     * <li><p>ICP filing query method:
     * Go to the <a href="https://beian.miit.gov.cn/#/Integrated/recordQuery">MIIT Service Platform</a> to query the ICP filing and go to the details page.</p>
     * </li>
     * <li><p>ICP filing file information uploaded to OSS. File upload requirements:</p>
     * </li>
     * </ol>
     * <ul>
     * <li>The name of the file to be uploaded cannot contain Chinese characters or special characters.</li>
     * <li>Only JPG, PNG, GIF, and JPEG image formats are supported. The image size cannot exceed 5 MB.</li>
     * <li>The screenshot must contain the complete URL.</li>
     * <li>Select APP for the filing type in the search.</li>
     * <li>The name of the sponsoring unit must be exactly the same as the name of the enterprise or institution associated with the signature qualification.</li>
     * <li>The ICP filing/license number must be complete and clear.</li>
     * <li>The service name must be exactly the same as the signature name.</li>
     * </ul>
     * <ol start="3">
     * <li>How to obtain the fileKey: <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files through OSS</a>.</li>
     * </ol>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456/test1719383196031.jpg</p>
     */
    @NameInMap("AppIcpRecordPic")
    public String appIcpRecordPic;

    /**
     * <p>ICP filing: the name of the sponsoring unit. The length cannot exceed 50 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Computing Ltd</p>
     */
    @NameInMap("AppPrincipalUnitName")
    public String appPrincipalUnitName;

    /**
     * <p>The OSS key of the APP actual runtime screenshot.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value sample value sample value</p>
     */
    @NameInMap("AppRuntimePic")
    public String appRuntimePic;

    /**
     * <p>ICP filing: the service name. The length cannot exceed 15 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("AppServiceName")
    public String appServiceName;

    /**
     * <p>The OSS key of the APP app store download screenshot.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value sample value sample value</p>
     */
    @NameInMap("AppStoreDownloadPic")
    public String appStoreDownloadPic;

    /**
     * <p>The APP app store link.</p>
     * <blockquote>
     * <ul>
     * <li>The link must start with http:// or https://.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://apps.apple.com/cn/app/alibaba-cloud/id981011420">https://apps.apple.com/cn/app/alibaba-cloud/id981011420</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static CreateSmsAppIcpRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSmsAppIcpRecordRequest self = new CreateSmsAppIcpRecordRequest();
        return TeaModel.build(map, self);
    }

    public CreateSmsAppIcpRecordRequest setAppApprovalDate(String appApprovalDate) {
        this.appApprovalDate = appApprovalDate;
        return this;
    }
    public String getAppApprovalDate() {
        return this.appApprovalDate;
    }

    public CreateSmsAppIcpRecordRequest setAppIcpLicenseNumber(String appIcpLicenseNumber) {
        this.appIcpLicenseNumber = appIcpLicenseNumber;
        return this;
    }
    public String getAppIcpLicenseNumber() {
        return this.appIcpLicenseNumber;
    }

    public CreateSmsAppIcpRecordRequest setAppIcpRecordPic(String appIcpRecordPic) {
        this.appIcpRecordPic = appIcpRecordPic;
        return this;
    }
    public String getAppIcpRecordPic() {
        return this.appIcpRecordPic;
    }

    public CreateSmsAppIcpRecordRequest setAppPrincipalUnitName(String appPrincipalUnitName) {
        this.appPrincipalUnitName = appPrincipalUnitName;
        return this;
    }
    public String getAppPrincipalUnitName() {
        return this.appPrincipalUnitName;
    }

    public CreateSmsAppIcpRecordRequest setAppRuntimePic(String appRuntimePic) {
        this.appRuntimePic = appRuntimePic;
        return this;
    }
    public String getAppRuntimePic() {
        return this.appRuntimePic;
    }

    public CreateSmsAppIcpRecordRequest setAppServiceName(String appServiceName) {
        this.appServiceName = appServiceName;
        return this;
    }
    public String getAppServiceName() {
        return this.appServiceName;
    }

    public CreateSmsAppIcpRecordRequest setAppStoreDownloadPic(String appStoreDownloadPic) {
        this.appStoreDownloadPic = appStoreDownloadPic;
        return this;
    }
    public String getAppStoreDownloadPic() {
        return this.appStoreDownloadPic;
    }

    public CreateSmsAppIcpRecordRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public CreateSmsAppIcpRecordRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateSmsAppIcpRecordRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateSmsAppIcpRecordRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
