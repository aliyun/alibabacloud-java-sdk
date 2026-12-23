// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanExecutionRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the operation is executed as the user identified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The proxy user identifier that corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or a user attribute code. Specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier that corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or a user attribute code. Specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN-20261214-0123456789ab</p>
     */
    @NameInMap("taskKey")
    public String taskKey;

    /**
     * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetSessionScanExecutionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanExecutionRequest self = new GetSessionScanExecutionRequest();
        return TeaModel.build(map, self);
    }

    public GetSessionScanExecutionRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public GetSessionScanExecutionRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public GetSessionScanExecutionRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public GetSessionScanExecutionRequest setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

    public GetSessionScanExecutionRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
