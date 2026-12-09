// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyInstanceMonitorTypeRequest extends TeaModel {
    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qj****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The monitoring and alerting feature type.</p>
     * 
     * <strong>example:</strong>
     * <p>ARMS</p>
     */
    @NameInMap("MonitorType")
    public String monitorType;

    /**
     * <p>The region ID of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The Alibaba Cloud account ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****</p>
     */
    @NameInMap("Uid")
    public String uid;

    public static ModifyInstanceMonitorTypeRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstanceMonitorTypeRequest self = new ModifyInstanceMonitorTypeRequest();
        return TeaModel.build(map, self);
    }

    public ModifyInstanceMonitorTypeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyInstanceMonitorTypeRequest setMonitorType(String monitorType) {
        this.monitorType = monitorType;
        return this;
    }
    public String getMonitorType() {
        return this.monitorType;
    }

    public ModifyInstanceMonitorTypeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyInstanceMonitorTypeRequest setUid(String uid) {
        this.uid = uid;
        return this;
    }
    public String getUid() {
        return this.uid;
    }

}
