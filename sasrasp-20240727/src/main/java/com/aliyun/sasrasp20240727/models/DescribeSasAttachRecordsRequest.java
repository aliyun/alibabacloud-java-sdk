// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasAttachRecordsRequest extends TeaModel {
    /**
     * <p>The application ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>67e280fb866f097cf07d****</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>The region ID of the onboarded asset.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("AttachRegionId")
    public String attachRegionId;

    /**
     * <p>The accessed state of the RASP probe. Valid values:</p>
     * <ul>
     * <li>0: All onboarded.</li>
     * <li>1: Partially onboarded.</li>
     * <li>2: Onboarding failed.</li>
     * <li>3: Onboarding.</li>
     * <li>4: Not onboarded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AttachState")
    public Long attachState;

    /**
     * <p>The RASP probe onboarding switch. Valid values:</p>
     * <ul>
     * <li>ON: Enabled.</li>
     * <li>OFF: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ON</p>
     */
    @NameInMap("AttachSwitch")
    public String attachSwitch;

    /**
     * <p>The UUID of the ECS asset in Security Center. If both EcsUuID and HostIdList are specified, only records that meet both conditions are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("EcsUuID")
    public String ecsUuID;

    /**
     * <p>The host ID list. If both EcsUuID and HostIdList are specified, only records that meet both conditions are returned.</p>
     */
    @NameInMap("HostIdList")
    public java.util.List<String> hostIdList;

    /**
     * <p>The RASP probe installation status. The value is a numeric string and has the same meaning as the response parameter InstallState. Valid values:</p>
     * <ul>
     * <li>0: Installed.</li>
     * <li>1: Installing.</li>
     * <li>2: Installation failed.</li>
     * <li>3: Installation timed out.</li>
     * <li>4: Uninstalled.</li>
     * <li>5: Uninstalling.</li>
     * <li>6: Uninstallation failed.</li>
     * <li>7: Uninstallation timed out.</li>
     * </ul>
     * <p>The list and count of host onboarding records are filtered based on this parameter. The list of SAE onboarding records is not filtered based on this parameter. If SaeAppId is specified, the SAE count is filtered based on this parameter. If SaeAppId is not specified, neither the merged SAE list nor the count is filtered based on this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("InstallState")
    public String installState;

    /**
     * <p>The instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>Name</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The public IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>152.6.52.1</p>
     */
    @NameInMap("InternetIp")
    public String internetIp;

    /**
     * <p>The private IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("IntranetIp")
    public String intranetIp;

    /**
     * <p>The compatibility parameter. This parameter does not affect the response.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The page number. Pages start from 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return on each page. Valid values: 1 to 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The ID of the Serverless App Engine (SAE) application under the current account. The application is not required to belong to the application group specified by ApplicationId.</p>
     * 
     * <strong>example:</strong>
     * <p>7171a6ca-d1cd-4928-8642-7d5cfe69****</p>
     */
    @NameInMap("SaeAppId")
    public String saeAppId;

    /**
     * <p>The name of the vendor to which the asset belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>ALIYUN</p>
     */
    @NameInMap("VendorName")
    public String vendorName;

    public static DescribeSasAttachRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasAttachRecordsRequest self = new DescribeSasAttachRecordsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSasAttachRecordsRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public DescribeSasAttachRecordsRequest setAttachRegionId(String attachRegionId) {
        this.attachRegionId = attachRegionId;
        return this;
    }
    public String getAttachRegionId() {
        return this.attachRegionId;
    }

    public DescribeSasAttachRecordsRequest setAttachState(Long attachState) {
        this.attachState = attachState;
        return this;
    }
    public Long getAttachState() {
        return this.attachState;
    }

    public DescribeSasAttachRecordsRequest setAttachSwitch(String attachSwitch) {
        this.attachSwitch = attachSwitch;
        return this;
    }
    public String getAttachSwitch() {
        return this.attachSwitch;
    }

    public DescribeSasAttachRecordsRequest setEcsUuID(String ecsUuID) {
        this.ecsUuID = ecsUuID;
        return this;
    }
    public String getEcsUuID() {
        return this.ecsUuID;
    }

    public DescribeSasAttachRecordsRequest setHostIdList(java.util.List<String> hostIdList) {
        this.hostIdList = hostIdList;
        return this;
    }
    public java.util.List<String> getHostIdList() {
        return this.hostIdList;
    }

    public DescribeSasAttachRecordsRequest setInstallState(String installState) {
        this.installState = installState;
        return this;
    }
    public String getInstallState() {
        return this.installState;
    }

    public DescribeSasAttachRecordsRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public DescribeSasAttachRecordsRequest setInternetIp(String internetIp) {
        this.internetIp = internetIp;
        return this;
    }
    public String getInternetIp() {
        return this.internetIp;
    }

    public DescribeSasAttachRecordsRequest setIntranetIp(String intranetIp) {
        this.intranetIp = intranetIp;
        return this;
    }
    public String getIntranetIp() {
        return this.intranetIp;
    }

    public DescribeSasAttachRecordsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeSasAttachRecordsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSasAttachRecordsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeSasAttachRecordsRequest setSaeAppId(String saeAppId) {
        this.saeAppId = saeAppId;
        return this;
    }
    public String getSaeAppId() {
        return this.saeAppId;
    }

    public DescribeSasAttachRecordsRequest setVendorName(String vendorName) {
        this.vendorName = vendorName;
        return this;
    }
    public String getVendorName() {
        return this.vendorName;
    }

}
