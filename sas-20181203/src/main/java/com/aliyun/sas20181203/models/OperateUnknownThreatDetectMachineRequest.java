// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OperateUnknownThreatDetectMachineRequest extends TeaModel {
    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li><strong>restart_study</strong>: Restarts learning.</li>
     * <li><strong>increment_study</strong>: Performs incremental learning.</li>
     * <li><strong>change_status</strong>: Changes the status.</li>
     * </ul>
     * <p>This parameter is required. If it is not provided, the service returns an InvalidOperateType fault (HTTP 400) with the error message &quot;operateType must not be null!&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>restart_study</p>
     */
    @NameInMap("OperateType")
    public String operateType;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The target status. Valid values:</p>
     * <ul>
     * <li><strong>monitoring</strong>: Monitoring.</li>
     * <li><strong>blocking</strong>: Blocking.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>monitoring</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The list of server UUIDs. This parameter is required. If it is not provided, the service returns an InvalidUuid fault (HTTP 400) with the error message &quot;uuid must not be null!&quot;. The UUIDs must belong to registered server assets under the current account. You can obtain the UUIDs by invoking the DescribeCloudCenterInstances operation. The assets must be connected to intelligent behavior analytics (unknown threat detection). The server verifies that each UUID has a corresponding server record under the current account. You cannot perform operations on assets that are not connected.</p>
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

    public OperateUnknownThreatDetectMachineRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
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
