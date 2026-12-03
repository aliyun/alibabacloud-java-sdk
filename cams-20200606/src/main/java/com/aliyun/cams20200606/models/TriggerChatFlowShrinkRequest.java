// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class TriggerChatFlowShrinkRequest extends TeaModel {
    /**
     * <p>The time when the event is declared to occur, which is the time when the flow is triggered. This is generally the time when the request is constructed. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1731502129000</p>
     */
    @NameInMap("ClaimTimeMillis")
    public Long claimTimeMillis;

    /**
     * <p>The input parameters in key-value format. The keys must match the input parameter policies that you configured for the start node of the flow. To view the variable names of the start node, click the name of the flow with a manual trigger in the <a href="https://chatapp.console.aliyun.com/ChatFlowBuilder">Flow Editor</a> console to go to the canvas orchestration page.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;my_biz_data_0&quot;: &quot;hi&quot;,
     *   &quot;my_biz_data_1&quot;: &quot;1024&quot;
     * }</p>
     */
    @NameInMap("Data")
    public String dataShrink;

    /**
     * <p>The time when the event is declared to be discarded, which is the expiration time for triggering the flow. If this field is specified and the response time after the request is initiated exceeds this time, the flow trigger is canceled. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1731502729000</p>
     */
    @NameInMap("DiscardTimeMillis")
    public Long discardTimeMillis;

    /**
     * <p>The flow code. You can view the flow code in the <a href="https://chatapp.console.aliyun.com/ChatFlowBuilder">Flow Editor</a> console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>9ccc41**************************</p>
     */
    @NameInMap("FlowCode")
    public String flowCode;

    /**
     * <p>The custom serial number of the external system. This number is used to associate with the serial number of the external business system. After the flow is triggered, you can obtain this parameter in the flow.</p>
     * 
     * <strong>example:</strong>
     * <p>8d4acf7e-e360-eb83-6d74-fcf9c4538fda</p>
     */
    @NameInMap("OutId")
    public String outId;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The custom unique ID of the event. This ID is used to ensure idempotence for the trigger. Do not include any business semantics in this ID. After the flow is triggered, you can obtain this parameter in the flow.</p>
     * 
     * <strong>example:</strong>
     * <p>c68622e6-5f0d-c8a4-af41-e949c2a7580e</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static TriggerChatFlowShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TriggerChatFlowShrinkRequest self = new TriggerChatFlowShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TriggerChatFlowShrinkRequest setClaimTimeMillis(Long claimTimeMillis) {
        this.claimTimeMillis = claimTimeMillis;
        return this;
    }
    public Long getClaimTimeMillis() {
        return this.claimTimeMillis;
    }

    public TriggerChatFlowShrinkRequest setDataShrink(String dataShrink) {
        this.dataShrink = dataShrink;
        return this;
    }
    public String getDataShrink() {
        return this.dataShrink;
    }

    public TriggerChatFlowShrinkRequest setDiscardTimeMillis(Long discardTimeMillis) {
        this.discardTimeMillis = discardTimeMillis;
        return this;
    }
    public Long getDiscardTimeMillis() {
        return this.discardTimeMillis;
    }

    public TriggerChatFlowShrinkRequest setFlowCode(String flowCode) {
        this.flowCode = flowCode;
        return this;
    }
    public String getFlowCode() {
        return this.flowCode;
    }

    public TriggerChatFlowShrinkRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public TriggerChatFlowShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public TriggerChatFlowShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public TriggerChatFlowShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public TriggerChatFlowShrinkRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
