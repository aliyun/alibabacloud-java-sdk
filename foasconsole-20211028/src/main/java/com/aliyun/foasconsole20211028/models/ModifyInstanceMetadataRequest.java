// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyInstanceMetadataRequest extends TeaModel {
    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qj****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The new name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>flink-demo-workspace</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The region ID of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyInstanceMetadataRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstanceMetadataRequest self = new ModifyInstanceMetadataRequest();
        return TeaModel.build(map, self);
    }

    public ModifyInstanceMetadataRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyInstanceMetadataRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public ModifyInstanceMetadataRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
