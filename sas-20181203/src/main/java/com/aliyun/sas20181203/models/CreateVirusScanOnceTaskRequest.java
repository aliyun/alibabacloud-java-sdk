// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateVirusScanOnceTaskRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. Different requests must use different tokens. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform a dry run on this request. A value of true indicates that only the request is checked and no actual operation is performed. A value of false indicates that the request is normally executed. Default value: false.</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The extended information field:</p>
     * <ul>
     * <li><strong>additionType</strong>: extended scan type</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;additionType&quot;:[&quot;SCAN_MEMORY&quot;]}</p>
     */
    @NameInMap("Param")
    public String param;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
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
     * <p>The scan path information required for a custom scan.</p>
     */
    @NameInMap("ScanPath")
    public java.util.List<String> scanPath;

    /**
     * <p>The scan type of the virus scan. Valid values:</p>
     * <ul>
     * <li><strong>system</strong>: system scan</li>
     * <li><strong>user</strong>: custom scan</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>system</p>
     */
    @NameInMap("ScanType")
    public String scanType;

    /**
     * <p>The key that stores the asset information.</p>
     * <blockquote>
     * <p>You can call the <a href="~~GetAssetSelectionConfig~~">GetAssetSelectionConfig</a> operation to obtain this parameter.
     * Note: This parameter is actually required. If it is not provided, the operation returns a param_error (HTTP 400) with the error message &quot;selectionKey can not be null&quot;.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>845de1ec-4b08-42e1-b564-31321e48xxxx</p>
     */
    @NameInMap("SelectionKey")
    public String selectionKey;

    public static CreateVirusScanOnceTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVirusScanOnceTaskRequest self = new CreateVirusScanOnceTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateVirusScanOnceTaskRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateVirusScanOnceTaskRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateVirusScanOnceTaskRequest setParam(String param) {
        this.param = param;
        return this;
    }
    public String getParam() {
        return this.param;
    }

    public CreateVirusScanOnceTaskRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateVirusScanOnceTaskRequest setScanPath(java.util.List<String> scanPath) {
        this.scanPath = scanPath;
        return this;
    }
    public java.util.List<String> getScanPath() {
        return this.scanPath;
    }

    public CreateVirusScanOnceTaskRequest setScanType(String scanType) {
        this.scanType = scanType;
        return this;
    }
    public String getScanType() {
        return this.scanType;
    }

    public CreateVirusScanOnceTaskRequest setSelectionKey(String selectionKey) {
        this.selectionKey = selectionKey;
        return this;
    }
    public String getSelectionKey() {
        return this.selectionKey;
    }

}
