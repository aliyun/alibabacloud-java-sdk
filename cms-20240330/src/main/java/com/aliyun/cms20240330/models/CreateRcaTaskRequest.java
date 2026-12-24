// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateRcaTaskRequest extends TeaModel {
    /**
     * <p>alertRuleId</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("alertRuleId")
    public String alertRuleId;

    /**
     * <p>The name of the digital employee corresponding to <code>threadId</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>apsara-ops</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>incidentUuid</p>
     * 
     * <strong>example:</strong>
     * <p>incident-xxx</p>
     */
    @NameInMap("incidentUuid")
    public String incidentUuid;

    /**
     * <p>The region ID of the root cause analysis task. When initiating analysis by alert, the operation queries alert rules in this region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("rcaRegionId")
    public String rcaRegionId;

    /**
     * <p>The ID of the digital employee conversation. Initiate a digital employee conversation first, and then pass the obtained conversation ID to this operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-k8m3p2-6r0sq4bv1dz9c</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>transId</p>
     * 
     * <strong>example:</strong>
     * <p>trans-xxx</p>
     */
    @NameInMap("transId")
    public String transId;

    /**
     * <p>The name of the CloudMonitor workspace where the event or alert rule resides.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-rca-demo</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateRcaTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRcaTaskRequest self = new CreateRcaTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateRcaTaskRequest setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public CreateRcaTaskRequest setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public CreateRcaTaskRequest setIncidentUuid(String incidentUuid) {
        this.incidentUuid = incidentUuid;
        return this;
    }
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    public CreateRcaTaskRequest setRcaRegionId(String rcaRegionId) {
        this.rcaRegionId = rcaRegionId;
        return this;
    }
    public String getRcaRegionId() {
        return this.rcaRegionId;
    }

    public CreateRcaTaskRequest setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public CreateRcaTaskRequest setTransId(String transId) {
        this.transId = transId;
        return this;
    }
    public String getTransId() {
        return this.transId;
    }

    public CreateRcaTaskRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
