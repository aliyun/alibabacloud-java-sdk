// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RunSessionScanTaskRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the scan is executed as the user specified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>Specifies whether to confirm the upgrade of the data extraction scope for historical scans. Default value: false. The upgrade takes effect only after confirmation.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("confirmScopeChange")
    public Boolean confirmScopeChange;

    /**
     * <p>The task definition ID, which is returned by the create or list task operation. The value must be a positive integer in string format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The idempotency key for the submission. The value must be 1 to 128 characters in length. Use the original value for retries and a new value for new operations.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>b67af4b4-23e9-4384-8bb1-1199fd2b67c4</p>
     */
    @NameInMap("requestKey")
    public String requestKey;

    /**
     * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static RunSessionScanTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        RunSessionScanTaskRequest self = new RunSessionScanTaskRequest();
        return TeaModel.build(map, self);
    }

    public RunSessionScanTaskRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public RunSessionScanTaskRequest setConfirmScopeChange(Boolean confirmScopeChange) {
        this.confirmScopeChange = confirmScopeChange;
        return this;
    }
    public Boolean getConfirmScopeChange() {
        return this.confirmScopeChange;
    }

    public RunSessionScanTaskRequest setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public RunSessionScanTaskRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public RunSessionScanTaskRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public RunSessionScanTaskRequest setRequestKey(String requestKey) {
        this.requestKey = requestKey;
        return this;
    }
    public String getRequestKey() {
        return this.requestKey;
    }

    public RunSessionScanTaskRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
