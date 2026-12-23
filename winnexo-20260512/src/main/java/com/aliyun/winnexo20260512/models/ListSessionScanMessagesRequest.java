// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanMessagesRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If specified, the operation is executed as the user identified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The pagination cursor for unaccepted turns. Set this parameter to the nextBeforeFailedGenerationId value returned from the previous page. Omit this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>gen-03</p>
     */
    @NameInMap("beforeFailedGenerationId")
    public String beforeFailedGenerationId;

    /**
     * <p>The pagination cursor for messages. Set this parameter to the nextBeforeMessageId value returned from the previous page. Omit this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-21</p>
     */
    @NameInMap("beforeMessageId")
    public String beforeMessageId;

    /**
     * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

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

    public static ListSessionScanMessagesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanMessagesRequest self = new ListSessionScanMessagesRequest();
        return TeaModel.build(map, self);
    }

    public ListSessionScanMessagesRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public ListSessionScanMessagesRequest setBeforeFailedGenerationId(String beforeFailedGenerationId) {
        this.beforeFailedGenerationId = beforeFailedGenerationId;
        return this;
    }
    public String getBeforeFailedGenerationId() {
        return this.beforeFailedGenerationId;
    }

    public ListSessionScanMessagesRequest setBeforeMessageId(String beforeMessageId) {
        this.beforeMessageId = beforeMessageId;
        return this;
    }
    public String getBeforeMessageId() {
        return this.beforeMessageId;
    }

    public ListSessionScanMessagesRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public ListSessionScanMessagesRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public ListSessionScanMessagesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListSessionScanMessagesRequest setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

    public ListSessionScanMessagesRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
