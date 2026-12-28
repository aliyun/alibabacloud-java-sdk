// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class JoinWebLockProcessWhiteListRequest extends TeaModel {
    /**
     * <p>The list of process paths.</p>
     * <p>This parameter is required. If it is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is processPath&quot;.</p>
     * <p>Note: The required flag in the schema is set to false, which is inconsistent with the actual behavior. You must provide this parameter when you call the operation.</p>
     */
    @NameInMap("ProcessPaths")
    public java.util.List<String> processPaths;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The UUIDs of the servers to be added to the tamper-proofing process whitelist. Separate multiple UUIDs with commas (,).</p>
     * <p>This parameter is required. If it is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is uuids&quot;.</p>
     * <p>Note: The required flag in the schema is set to false, which is inconsistent with the actual behavior. You must provide this parameter when you call the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>0c1714dc-f7a3-4265-8364-7aa3fce8****,1cc45e7d-7698-4b2c-89d8-e8cba407****</p>
     */
    @NameInMap("Uuids")
    public String uuids;

    public static JoinWebLockProcessWhiteListRequest build(java.util.Map<String, ?> map) throws Exception {
        JoinWebLockProcessWhiteListRequest self = new JoinWebLockProcessWhiteListRequest();
        return TeaModel.build(map, self);
    }

    public JoinWebLockProcessWhiteListRequest setProcessPaths(java.util.List<String> processPaths) {
        this.processPaths = processPaths;
        return this;
    }
    public java.util.List<String> getProcessPaths() {
        return this.processPaths;
    }

    public JoinWebLockProcessWhiteListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public JoinWebLockProcessWhiteListRequest setUuids(String uuids) {
        this.uuids = uuids;
        return this;
    }
    public String getUuids() {
        return this.uuids;
    }

}
