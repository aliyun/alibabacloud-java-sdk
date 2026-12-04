// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RecommendNextActionsRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If this parameter is passed, the operation is executed as the user specified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The extraction instruction.</p>
     * 
     * <strong>example:</strong>
     * <p>Recommend only next steps related to data analysis</p>
     */
    @NameInMap("customPrompt")
    public String customPrompt;

    /**
     * <p>The proxy user code, which is unique within the tenant. This parameter is used only when the application credential is configured as source_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user ID, which is the WINNEXO platform user ID. This parameter is used only when the application credential is configured as winnexo_uid.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The output type: conversation, skill, or task.</p>
     * 
     * <strong>example:</strong>
     * <p>followUpOnly</p>
     */
    @NameInMap("outputType")
    public String outputType;

    /**
     * <p>The number of recent messages used to assemble the contextual information.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("recentMessageCount")
    public Long recentMessageCount;

    /**
     * <p>The session ID used for filtering. If specified, all Active and Expired status information associated with this session is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>exampleSessionId</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>The tenant ID. This is a common parameter. For winnexo-cli, pass this parameter explicitly by using --tenant-id.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static RecommendNextActionsRequest build(java.util.Map<String, ?> map) throws Exception {
        RecommendNextActionsRequest self = new RecommendNextActionsRequest();
        return TeaModel.build(map, self);
    }

    public RecommendNextActionsRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public RecommendNextActionsRequest setCustomPrompt(String customPrompt) {
        this.customPrompt = customPrompt;
        return this;
    }
    public String getCustomPrompt() {
        return this.customPrompt;
    }

    public RecommendNextActionsRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public RecommendNextActionsRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public RecommendNextActionsRequest setOutputType(String outputType) {
        this.outputType = outputType;
        return this;
    }
    public String getOutputType() {
        return this.outputType;
    }

    public RecommendNextActionsRequest setRecentMessageCount(Long recentMessageCount) {
        this.recentMessageCount = recentMessageCount;
        return this;
    }
    public Long getRecentMessageCount() {
        return this.recentMessageCount;
    }

    public RecommendNextActionsRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public RecommendNextActionsRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
