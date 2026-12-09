// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyDnsShrinkRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>a6f35c0ff7****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The list of mappings between hostnames and IP addresses.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("HostAliases")
    public String hostAliasesShrink;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qj****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The region ID of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyDnsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDnsShrinkRequest self = new ModifyDnsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDnsShrinkRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ModifyDnsShrinkRequest setHostAliasesShrink(String hostAliasesShrink) {
        this.hostAliasesShrink = hostAliasesShrink;
        return this;
    }
    public String getHostAliasesShrink() {
        return this.hostAliasesShrink;
    }

    public ModifyDnsShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyDnsShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
