// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OperateUnknownThreatDetectMachineRequest extends TeaModel {
    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li><strong>restart_study</strong>: Restarts learning.</li>
     * <li><strong>increment_study</strong>: Performs incremental learning.</li>
     * <li><strong>change_status</strong>: Modifies the status.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>restart_study</p>
     */
    @NameInMap("OperateType")
    public String operateType;

    /**
     * <p>The target status. Valid values:</p>
     * <ul>
     * <li><strong>monitoring</strong>: Alerting.</li>
     * <li><strong>blocking</strong>: Blocking.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>monitoring</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The list of server UUIDs.</p>
     */
    @NameInMap("UuidList")
    public java.util.List<String> uuidList;

    public static OperateUnknownThreatDetectMachineRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateUnknownThreatDetectMachineRequest self = new OperateUnknownThreatDetectMachineRequest();
        return TeaModel.build(map, self);
    }

    public OperateUnknownThreatDetectMachineRequest setOperateType(String operateType) {
        this.operateType = operateType;
        return this;
    }
    public String getOperateType() {
        return this.operateType;
    }

    public OperateUnknownThreatDetectMachineRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public OperateUnknownThreatDetectMachineRequest setUuidList(java.util.List<String> uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

}
