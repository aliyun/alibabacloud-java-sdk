// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class CreateChatFlowRequest extends TeaModel {
    /**
     * <p>The business tenant code. Default value: ALICOM_OPAAS.</p>
     * 
     * <strong>example:</strong>
     * <p>ALICOM_OPAAS</p>
     */
    @NameInMap("BizCode")
    public String bizCode;

    /**
     * <p>The business extension information. Default value: an empty collection.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("BizExtend")
    public java.util.Map<String, ?> bizExtend;

    /**
     * <p>The source flow code.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("CreateFromFlowCode")
    public String createFromFlowCode;

    /**
     * <p>The source flow version.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("CreateFromFlowVersion")
    public String createFromFlowVersion;

    /**
     * <p>The flow trigger type. Valid values:</p>
     * <ul>
     * <li>TriggeredManually</li>
     * <li>TriggeredByWhatsApp</li>
     * <li>TriggeredByMessenger</li>
     * <li>TriggeredByInstagram</li>
     * <li>TriggeredByViber</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>TriggeredByWhatsApp</p>
     */
    @NameInMap("FlowTriggerType")
    public String flowTriggerType;

    /**
     * <p>The lifecycle extension input parameters.</p>
     */
    @NameInMap("LifeCycleExtendData")
    @Deprecated
    public java.util.Map<String, String> lifeCycleExtendData;

    /**
     * <p>The lifecycle extension input parameters.</p>
     */
    @NameInMap("LifeCycleExtendDataV2")
    public java.util.Map<String, ?> lifeCycleExtendDataV2;

    /**
     * <p>The creation mode.</p>
     * 
     * <strong>example:</strong>
     * <p>AI</p>
     */
    @NameInMap("Mode")
    public String mode;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The remark of the flow.</p>
     * 
     * <strong>example:</strong>
     * <p>Trigger verification template delivery via API</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The title of the flow.</p>
     * 
     * <strong>example:</strong>
     * <p>WhatsApp auto-reply</p>
     */
    @NameInMap("Title")
    public String title;

    public static CreateChatFlowRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateChatFlowRequest self = new CreateChatFlowRequest();
        return TeaModel.build(map, self);
    }

    public CreateChatFlowRequest setBizCode(String bizCode) {
        this.bizCode = bizCode;
        return this;
    }
    public String getBizCode() {
        return this.bizCode;
    }

    public CreateChatFlowRequest setBizExtend(java.util.Map<String, ?> bizExtend) {
        this.bizExtend = bizExtend;
        return this;
    }
    public java.util.Map<String, ?> getBizExtend() {
        return this.bizExtend;
    }

    public CreateChatFlowRequest setCreateFromFlowCode(String createFromFlowCode) {
        this.createFromFlowCode = createFromFlowCode;
        return this;
    }
    public String getCreateFromFlowCode() {
        return this.createFromFlowCode;
    }

    public CreateChatFlowRequest setCreateFromFlowVersion(String createFromFlowVersion) {
        this.createFromFlowVersion = createFromFlowVersion;
        return this;
    }
    public String getCreateFromFlowVersion() {
        return this.createFromFlowVersion;
    }

    public CreateChatFlowRequest setFlowTriggerType(String flowTriggerType) {
        this.flowTriggerType = flowTriggerType;
        return this;
    }
    public String getFlowTriggerType() {
        return this.flowTriggerType;
    }

    @Deprecated
    public CreateChatFlowRequest setLifeCycleExtendData(java.util.Map<String, String> lifeCycleExtendData) {
        this.lifeCycleExtendData = lifeCycleExtendData;
        return this;
    }
    public java.util.Map<String, String> getLifeCycleExtendData() {
        return this.lifeCycleExtendData;
    }

    public CreateChatFlowRequest setLifeCycleExtendDataV2(java.util.Map<String, ?> lifeCycleExtendDataV2) {
        this.lifeCycleExtendDataV2 = lifeCycleExtendDataV2;
        return this;
    }
    public java.util.Map<String, ?> getLifeCycleExtendDataV2() {
        return this.lifeCycleExtendDataV2;
    }

    public CreateChatFlowRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public CreateChatFlowRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateChatFlowRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateChatFlowRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateChatFlowRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateChatFlowRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
