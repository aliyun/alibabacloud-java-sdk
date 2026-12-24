// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.thirdswaicall20251127.models;

import com.aliyun.tea.*;

public class CreateCallOutboundInstantRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>13800138000</p>
     */
    @NameInMap("CalledNumber")
    public String calledNumber;

    /**
     * <strong>example:</strong>
     * <p>057188888888</p>
     */
    @NameInMap("CallerNumber")
    public String callerNumber;

    /**
     * <strong>example:</strong>
     * <p>abc123***</p>
     */
    @NameInMap("CallerUacAccountId")
    public String callerUacAccountId;

    /**
     * <strong>example:</strong>
     * <p>1ab92c</p>
     */
    @NameInMap("CurrentWorkspaceCode")
    public String currentWorkspaceCode;

    /**
     * <strong>example:</strong>
     * <p>abc123***</p>
     */
    @NameInMap("CurrentWorkspaceId")
    public String currentWorkspaceId;

    /**
     * <strong>example:</strong>
     * <p>line_001</p>
     */
    @NameInMap("CustomerLineCode")
    public String customerLineCode;

    /**
     * <strong>example:</strong>
     * <p>张三</p>
     */
    @NameInMap("CustomerName")
    public String customerName;

    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EncryptCall")
    public Boolean encryptCall;

    /**
     * <strong>example:</strong>
     * <p>dsadas12312</p>
     */
    @NameInMap("OutBizId")
    public String outBizId;

    /**
     * <strong>example:</strong>
     * <p>{&quot;start&quot;:&quot;2220&quot;}</p>
     */
    @NameInMap("PromptVariables")
    public String promptVariables;

    /**
     * <strong>example:</strong>
     * <p>132</p>
     */
    @NameInMap("TaskId")
    public Long taskId;

    public static CreateCallOutboundInstantRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCallOutboundInstantRequest self = new CreateCallOutboundInstantRequest();
        return TeaModel.build(map, self);
    }

    public CreateCallOutboundInstantRequest setCalledNumber(String calledNumber) {
        this.calledNumber = calledNumber;
        return this;
    }
    public String getCalledNumber() {
        return this.calledNumber;
    }

    public CreateCallOutboundInstantRequest setCallerNumber(String callerNumber) {
        this.callerNumber = callerNumber;
        return this;
    }
    public String getCallerNumber() {
        return this.callerNumber;
    }

    public CreateCallOutboundInstantRequest setCallerUacAccountId(String callerUacAccountId) {
        this.callerUacAccountId = callerUacAccountId;
        return this;
    }
    public String getCallerUacAccountId() {
        return this.callerUacAccountId;
    }

    public CreateCallOutboundInstantRequest setCurrentWorkspaceCode(String currentWorkspaceCode) {
        this.currentWorkspaceCode = currentWorkspaceCode;
        return this;
    }
    public String getCurrentWorkspaceCode() {
        return this.currentWorkspaceCode;
    }

    public CreateCallOutboundInstantRequest setCurrentWorkspaceId(String currentWorkspaceId) {
        this.currentWorkspaceId = currentWorkspaceId;
        return this;
    }
    public String getCurrentWorkspaceId() {
        return this.currentWorkspaceId;
    }

    public CreateCallOutboundInstantRequest setCustomerLineCode(String customerLineCode) {
        this.customerLineCode = customerLineCode;
        return this;
    }
    public String getCustomerLineCode() {
        return this.customerLineCode;
    }

    public CreateCallOutboundInstantRequest setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }
    public String getCustomerName() {
        return this.customerName;
    }

    public CreateCallOutboundInstantRequest setEncryptCall(Boolean encryptCall) {
        this.encryptCall = encryptCall;
        return this;
    }
    public Boolean getEncryptCall() {
        return this.encryptCall;
    }

    public CreateCallOutboundInstantRequest setOutBizId(String outBizId) {
        this.outBizId = outBizId;
        return this;
    }
    public String getOutBizId() {
        return this.outBizId;
    }

    public CreateCallOutboundInstantRequest setPromptVariables(String promptVariables) {
        this.promptVariables = promptVariables;
        return this;
    }
    public String getPromptVariables() {
        return this.promptVariables;
    }

    public CreateCallOutboundInstantRequest setTaskId(Long taskId) {
        this.taskId = taskId;
        return this;
    }
    public Long getTaskId() {
        return this.taskId;
    }

}
