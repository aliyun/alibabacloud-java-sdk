// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SubmitWorkflowNodeMessageRequest extends TeaModel {
    /**
     * <p>可选平台应用令牌，配合代理用户身份使用</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>协作空间ID</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_9401</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>发给节点的文本正文，不可全为空白</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>请按地区汇总。</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>工作项当前物理计划ID</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>plan_v3</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>工作流节点key，取自ListInstanceNodes</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>generate_report</p>
     */
    @NameInMap("nodeId")
    public String nodeId;

    /**
     * <p>代理用户编码，应用配置为 source_uid 时使用</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>代理平台用户ID，应用配置为 winnexo_uid 时使用</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>可选业务租户ID，取值须在调用身份可访问范围内</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static SubmitWorkflowNodeMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitWorkflowNodeMessageRequest self = new SubmitWorkflowNodeMessageRequest();
        return TeaModel.build(map, self);
    }

    public SubmitWorkflowNodeMessageRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public SubmitWorkflowNodeMessageRequest setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public SubmitWorkflowNodeMessageRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public SubmitWorkflowNodeMessageRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public SubmitWorkflowNodeMessageRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public SubmitWorkflowNodeMessageRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public SubmitWorkflowNodeMessageRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public SubmitWorkflowNodeMessageRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
