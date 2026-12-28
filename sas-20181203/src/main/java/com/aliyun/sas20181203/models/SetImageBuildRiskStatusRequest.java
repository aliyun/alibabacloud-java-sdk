// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetImageBuildRiskStatusRequest extends TeaModel {
    /**
     * <p>The list of image UUIDs. Separate multiple UUIDs with commas.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeImageInstances~~">DescribeImageInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>f382fccd88b94c5c8c864def681*****,ac32fccd88b94c5c8c864def681*****</p>
     */
    @NameInMap("ImageUuids")
    public String imageUuids;

    /**
     * <p>The ID of the member accounts of the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The risk keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>risk.type</p>
     */
    @NameInMap("RiskKey")
    public String riskKey;

    /**
     * <p>The status. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Unhandled.</li>
     * <li><strong>1</strong>: Ignored.</li>
     * <li><strong>2</strong>: False positive.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static SetImageBuildRiskStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        SetImageBuildRiskStatusRequest self = new SetImageBuildRiskStatusRequest();
        return TeaModel.build(map, self);
    }

    public SetImageBuildRiskStatusRequest setImageUuids(String imageUuids) {
        this.imageUuids = imageUuids;
        return this;
    }
    public String getImageUuids() {
        return this.imageUuids;
    }

    public SetImageBuildRiskStatusRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public SetImageBuildRiskStatusRequest setRiskKey(String riskKey) {
        this.riskKey = riskKey;
        return this;
    }
    public String getRiskKey() {
        return this.riskKey;
    }

    public SetImageBuildRiskStatusRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
