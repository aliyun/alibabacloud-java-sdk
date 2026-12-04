// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class DeleteAgentSessionRequest extends TeaModel {
    /**
     * <p>CodeAgent 应用标识；不传时默认为 winexo</p>
     * 
     * <strong>example:</strong>
     * <p>winexo</p>
     */
    @NameInMap("appId")
    public String appId;

    /**
     * <p>平台应用 Token（控制台签发）。传入后将以 opsUserId 或 opsUserCode 指定的用户身份执行</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>CodeAgent 运行环境标识；不传时由后端读取 CodeAgent 默认环境</p>
     * 
     * <strong>example:</strong>
     * <p>prod</p>
     */
    @NameInMap("env")
    public String env;

    /**
     * <p>代理用户标识值，与应用凭证配置的标识对应（winnexo_uid、source_uid 或用户属性编码）；与 opsUserId 任选其一传递，同时传递时以 opsUserId 为准</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>代理用户标识值，与应用凭证配置的标识对应（winnexo_uid、source_uid 或用户属性编码）；与 opsUserCode 任选其一传递，同时传递时以 opsUserId 为准</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>要删除沙箱资源的 CodeAgent Session ID</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>exampleSessionId</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>租户ID，公共参数，缺省时使用调用方默认租户；后端固定使用鉴权身份中的租户，调用方不能跨租户删除</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static DeleteAgentSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentSessionRequest self = new DeleteAgentSessionRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAgentSessionRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public DeleteAgentSessionRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public DeleteAgentSessionRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public DeleteAgentSessionRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public DeleteAgentSessionRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public DeleteAgentSessionRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public DeleteAgentSessionRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
