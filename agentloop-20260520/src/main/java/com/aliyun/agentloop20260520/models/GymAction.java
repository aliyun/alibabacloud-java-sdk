// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GymAction extends TeaModel {
    /**
     * <p>The action type name, such as smoke.</p>
     * 
     * <strong>example:</strong>
     * <p>smoke</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The reason for the action failure. This field is omitted when the action is not in a failed state.</p>
     * 
     * <strong>example:</strong>
     * <p>No trace found for the sample</p>
     */
    @NameInMap("failureReason")
    public String failureReason;

    /**
     * <p>The input parameters for the action. Sensitive information is filtered out. This field is optional and is omitted in ListGyms responses or when no parameters are provided.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;force&quot;:false}</p>
     */
    @NameInMap("params")
    public java.util.Map<String, ?> params;

    /**
     * <p>The extended results related to the action, such as verifiedAt and traceVerified for smoke. This field is omitted in ListGyms responses or when no results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;verifiedAt&quot;:&quot;2026-11-30T08:45:00Z&quot;,&quot;traceVerified&quot;:true}</p>
     */
    @NameInMap("result")
    public java.util.Map<String, ?> result;

    /**
     * <p>The action status. For example, for smoke, valid values are unverified, running, passed, or failed.</p>
     * 
     * <strong>example:</strong>
     * <p>passed</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The trigger ID of the latest action. This field is omitted during automatic runtime promotion.</p>
     * 
     * <strong>example:</strong>
     * <p>smoke-001</p>
     */
    @NameInMap("triggerId")
    public String triggerId;

    /**
     * <p>The last update time of the action status in ISO 8601 format. This field is omitted if the action has not been executed or has no timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T08:45:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    public static GymAction build(java.util.Map<String, ?> map) throws Exception {
        GymAction self = new GymAction();
        return TeaModel.build(map, self);
    }

    public GymAction setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public GymAction setFailureReason(String failureReason) {
        this.failureReason = failureReason;
        return this;
    }
    public String getFailureReason() {
        return this.failureReason;
    }

    public GymAction setParams(java.util.Map<String, ?> params) {
        this.params = params;
        return this;
    }
    public java.util.Map<String, ?> getParams() {
        return this.params;
    }

    public GymAction setResult(java.util.Map<String, ?> result) {
        this.result = result;
        return this;
    }
    public java.util.Map<String, ?> getResult() {
        return this.result;
    }

    public GymAction setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GymAction setTriggerId(String triggerId) {
        this.triggerId = triggerId;
        return this;
    }
    public String getTriggerId() {
        return this.triggerId;
    }

    public GymAction setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

}
