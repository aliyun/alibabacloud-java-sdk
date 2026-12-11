// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class InvokeGymActionResponseBody extends TeaModel {
    /**
     * <p>The name of the accepted gym action.</p>
     * 
     * <strong>example:</strong>
     * <p>smoke</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The snapshot of the gym resource after the action is accepted. The assets are omitted.</p>
     */
    @NameInMap("gym")
    public Gym gym;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The trigger ID of the current action. You can use this ID to query the execution result in the gym.actions list of the GetGym response.</p>
     * 
     * <strong>example:</strong>
     * <p>smoke-001</p>
     */
    @NameInMap("triggerId")
    public String triggerId;

    public static InvokeGymActionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InvokeGymActionResponseBody self = new InvokeGymActionResponseBody();
        return TeaModel.build(map, self);
    }

    public InvokeGymActionResponseBody setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public InvokeGymActionResponseBody setGym(Gym gym) {
        this.gym = gym;
        return this;
    }
    public Gym getGym() {
        return this.gym;
    }

    public InvokeGymActionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public InvokeGymActionResponseBody setTriggerId(String triggerId) {
        this.triggerId = triggerId;
        return this;
    }
    public String getTriggerId() {
        return this.triggerId;
    }

}
