// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SubmitWorkflowNodeMessageResponseBody extends TeaModel {
    /**
     * <p>业务状态码，成功为200</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>节点已有会话ID</p>
     * 
     * <strong>example:</strong>
     * <p>conv_123</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>当前物理计划ID</p>
     * 
     * <strong>example:</strong>
     * <p>plan_v3</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>业务状态说明</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>工作流节点key</p>
     * 
     * <strong>example:</strong>
     * <p>generate_report</p>
     */
    @NameInMap("nodeId")
    public String nodeId;

    /**
     * <p>消息已入队，可继续查询节点详情</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("queued")
    public Boolean queued;

    /**
     * <p>请求追踪ID</p>
     * 
     * <strong>example:</strong>
     * <p>019fe406-1b10-0065-a97d-2d1920c2a03d</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>已持久化的用户消息ID</p>
     * 
     * <strong>example:</strong>
     * <p>msg_123</p>
     */
    @NameInMap("userMessageId")
    public String userMessageId;

    public static SubmitWorkflowNodeMessageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitWorkflowNodeMessageResponseBody self = new SubmitWorkflowNodeMessageResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitWorkflowNodeMessageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SubmitWorkflowNodeMessageResponseBody setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public SubmitWorkflowNodeMessageResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public SubmitWorkflowNodeMessageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SubmitWorkflowNodeMessageResponseBody setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public SubmitWorkflowNodeMessageResponseBody setQueued(Boolean queued) {
        this.queued = queued;
        return this;
    }
    public Boolean getQueued() {
        return this.queued;
    }

    public SubmitWorkflowNodeMessageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitWorkflowNodeMessageResponseBody setUserMessageId(String userMessageId) {
        this.userMessageId = userMessageId;
        return this;
    }
    public String getUserMessageId() {
        return this.userMessageId;
    }

}
