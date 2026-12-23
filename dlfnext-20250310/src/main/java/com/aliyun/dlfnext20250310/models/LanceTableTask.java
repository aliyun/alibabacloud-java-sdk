// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class LanceTableTask extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>regression/child</p>
     */
    @NameInMap("branch")
    public String branch;

    /**
     * <strong>example:</strong>
     * <p>clg-lance-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    @NameInMap("compactEnabled")
    public Boolean compactEnabled;

    /**
     * <p>JSON object，键和值均为字符串；未配置时返回空对象 {}。</p>
     */
    @NameInMap("config")
    public java.util.Map<String, String> config;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("configVersion")
    public Long configVersion;

    /**
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("deploymentId")
    public String deploymentId;

    @NameInMap("due")
    public Boolean due;

    @NameInMap("indexEnabled")
    public Boolean indexEnabled;

    /**
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("intervalSeconds")
    public Integer intervalSeconds;

    /**
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("namespaceName")
    public String namespaceName;

    /**
     * <strong>example:</strong>
     * <p>1704070800000</p>
     */
    @NameInMap("nextRunAt")
    public Long nextRunAt;

    /**
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>documents</p>
     */
    @NameInMap("tableName")
    public String tableName;

    /**
     * <strong>example:</strong>
     * <p>oss://example-bucket/path/documents.lance</p>
     */
    @NameInMap("tableUri")
    public String tableUri;

    /**
     * <strong>example:</strong>
     * <p>1704067200000</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    public static LanceTableTask build(java.util.Map<String, ?> map) throws Exception {
        LanceTableTask self = new LanceTableTask();
        return TeaModel.build(map, self);
    }

    public LanceTableTask setBranch(String branch) {
        this.branch = branch;
        return this;
    }
    public String getBranch() {
        return this.branch;
    }

    public LanceTableTask setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public LanceTableTask setCompactEnabled(Boolean compactEnabled) {
        this.compactEnabled = compactEnabled;
        return this;
    }
    public Boolean getCompactEnabled() {
        return this.compactEnabled;
    }

    public LanceTableTask setConfig(java.util.Map<String, String> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    public LanceTableTask setConfigVersion(Long configVersion) {
        this.configVersion = configVersion;
        return this;
    }
    public Long getConfigVersion() {
        return this.configVersion;
    }

    public LanceTableTask setDeploymentId(String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }
    public String getDeploymentId() {
        return this.deploymentId;
    }

    public LanceTableTask setDue(Boolean due) {
        this.due = due;
        return this;
    }
    public Boolean getDue() {
        return this.due;
    }

    public LanceTableTask setIndexEnabled(Boolean indexEnabled) {
        this.indexEnabled = indexEnabled;
        return this;
    }
    public Boolean getIndexEnabled() {
        return this.indexEnabled;
    }

    public LanceTableTask setIntervalSeconds(Integer intervalSeconds) {
        this.intervalSeconds = intervalSeconds;
        return this;
    }
    public Integer getIntervalSeconds() {
        return this.intervalSeconds;
    }

    public LanceTableTask setNamespaceName(String namespaceName) {
        this.namespaceName = namespaceName;
        return this;
    }
    public String getNamespaceName() {
        return this.namespaceName;
    }

    public LanceTableTask setNextRunAt(Long nextRunAt) {
        this.nextRunAt = nextRunAt;
        return this;
    }
    public Long getNextRunAt() {
        return this.nextRunAt;
    }

    public LanceTableTask setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public LanceTableTask setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public LanceTableTask setTableUri(String tableUri) {
        this.tableUri = tableUri;
        return this;
    }
    public String getTableUri() {
        return this.tableUri;
    }

    public LanceTableTask setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

}
