// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetClusterInterceptionConfigRequest extends TeaModel {
    /**
     * <p>The cluster IDs. Separate multiple cluster IDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListClusterInterceptionConfig~~">ListClusterInterceptionConfig</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c60b77fe62093480db6164a3c2fa****</p>
     */
    @NameInMap("ClusterIds")
    public String clusterIds;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The operation to perform on the switch. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Enable.</li>
     * <li><strong>0</strong>: Disable.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SwitchOn")
    public Integer switchOn;

    /**
     * <p>The type of the switch to configure. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Interception feature switch.</li>
     * <li><strong>1</strong>: Interception type switch.</li>
     * <li><strong>2</strong>: Interception history switch.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SwitchType")
    public Integer switchType;

    public static SetClusterInterceptionConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        SetClusterInterceptionConfigRequest self = new SetClusterInterceptionConfigRequest();
        return TeaModel.build(map, self);
    }

    public SetClusterInterceptionConfigRequest setClusterIds(String clusterIds) {
        this.clusterIds = clusterIds;
        return this;
    }
    public String getClusterIds() {
        return this.clusterIds;
    }

    public SetClusterInterceptionConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public SetClusterInterceptionConfigRequest setSwitchOn(Integer switchOn) {
        this.switchOn = switchOn;
        return this;
    }
    public Integer getSwitchOn() {
        return this.switchOn;
    }

    public SetClusterInterceptionConfigRequest setSwitchType(Integer switchType) {
        this.switchType = switchType;
        return this;
    }
    public Integer getSwitchType() {
        return this.switchType;
    }

}
