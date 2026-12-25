// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyCloudVendorTrialConfigRequest extends TeaModel {
    /**
     * <p>The ID of the ActionTrail configuration to be modified.</p>
     * <blockquote>
     * <p>You can query the ID by calling <a href="~~DescribeCloudVendorAccountAKList~~">DescribeCloudVendorAccountAKList</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>23**</p>
     */
    @NameInMap("AuthId")
    public Long authId;

    /**
     * <p>The multi-cloud configuration information. Specify the following parameters based on the vendor:</p>
     * <ul>
     * <li>AWS: sqsQueueName and sqsRegion</li>
     * <li>Tencent: kafkaUserName, kafkaBootstrapServers, and kafkaTopic</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sqsRegion&quot;:&quot;us-west-2&quot;,&quot;sqsQueueName&quot;:&quot;****&quot;}</p>
     */
    @NameInMap("AuthInfo")
    public String authInfo;

    /**
     * <p>Specifies whether to delete the ActionTrail configuration. Valid values:</p>
     * <ul>
     * <li>true: Deletes the configuration.</li>
     * <li>false: Does not delete the configuration.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DeleteTrail")
    public Boolean deleteTrail;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The cloud asset vendor. Valid values:</p>
     * <ul>
     * <li><strong>Tencent</strong>: Tencent Cloud</li>
     * <li><strong>AWS</strong>: AWS</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Tencent</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    public static ModifyCloudVendorTrialConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyCloudVendorTrialConfigRequest self = new ModifyCloudVendorTrialConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyCloudVendorTrialConfigRequest setAuthId(Long authId) {
        this.authId = authId;
        return this;
    }
    public Long getAuthId() {
        return this.authId;
    }

    public ModifyCloudVendorTrialConfigRequest setAuthInfo(String authInfo) {
        this.authInfo = authInfo;
        return this;
    }
    public String getAuthInfo() {
        return this.authInfo;
    }

    public ModifyCloudVendorTrialConfigRequest setDeleteTrail(Boolean deleteTrail) {
        this.deleteTrail = deleteTrail;
        return this;
    }
    public Boolean getDeleteTrail() {
        return this.deleteTrail;
    }

    public ModifyCloudVendorTrialConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyCloudVendorTrialConfigRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

}
