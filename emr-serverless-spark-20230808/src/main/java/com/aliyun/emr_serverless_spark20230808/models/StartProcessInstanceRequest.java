// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class StartProcessInstanceRequest extends TeaModel {
    /**
     * <p>The trigger method of the workflow.</p>
     * 
     * <strong>example:</strong>
     * <p>BACKFILL</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>back fill test</p>
     */
    @NameInMap("comments")
    public String comments;

    /**
     * <p>The email address for receiving alert notifications.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
     */
    @NameInMap("email")
    public String email;

    /**
     * <p>The expected concurrency.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("expectedParallelismNumber")
    public Integer expectedParallelismNumber;

    /**
     * <p>The business time range for data backfill.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01 00:00:00,2026-12-03 23:59:59</p>
     */
    @NameInMap("interval")
    public String interval;

    /**
     * <p>Specifies whether the workflow runs in the production environment.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("isProd")
    public Boolean isProd;

    /**
     * <p>The workflow definition ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12***********</p>
     */
    @NameInMap("processDefinitionCode")
    public Long processDefinitionCode;

    /**
     * <p>The product code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SS</p>
     */
    @NameInMap("productNamespace")
    public String productNamespace;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The execution strategy.</p>
     * 
     * <strong>example:</strong>
     * <p>RUN_MODE_PARALLEL</p>
     */
    @NameInMap("runMode")
    public String runMode;

    /**
     * <p>The runtime queue.</p>
     * 
     * <strong>example:</strong>
     * <p>root_queue</p>
     */
    @NameInMap("runtimeQueue")
    public String runtimeQueue;

    /**
     * <p>The version hash code.</p>
     * 
     * <strong>example:</strong>
     * <p>dh*********</p>
     */
    @NameInMap("versionHashCode")
    public String versionHashCode;

    /**
     * <p>The version number of the workflow definition.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("versionNumber")
    public Integer versionNumber;

    public static StartProcessInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        StartProcessInstanceRequest self = new StartProcessInstanceRequest();
        return TeaModel.build(map, self);
    }

    public StartProcessInstanceRequest setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public StartProcessInstanceRequest setComments(String comments) {
        this.comments = comments;
        return this;
    }
    public String getComments() {
        return this.comments;
    }

    public StartProcessInstanceRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public StartProcessInstanceRequest setExpectedParallelismNumber(Integer expectedParallelismNumber) {
        this.expectedParallelismNumber = expectedParallelismNumber;
        return this;
    }
    public Integer getExpectedParallelismNumber() {
        return this.expectedParallelismNumber;
    }

    public StartProcessInstanceRequest setInterval(String interval) {
        this.interval = interval;
        return this;
    }
    public String getInterval() {
        return this.interval;
    }

    public StartProcessInstanceRequest setIsProd(Boolean isProd) {
        this.isProd = isProd;
        return this;
    }
    public Boolean getIsProd() {
        return this.isProd;
    }

    public StartProcessInstanceRequest setProcessDefinitionCode(Long processDefinitionCode) {
        this.processDefinitionCode = processDefinitionCode;
        return this;
    }
    public Long getProcessDefinitionCode() {
        return this.processDefinitionCode;
    }

    public StartProcessInstanceRequest setProductNamespace(String productNamespace) {
        this.productNamespace = productNamespace;
        return this;
    }
    public String getProductNamespace() {
        return this.productNamespace;
    }

    public StartProcessInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public StartProcessInstanceRequest setRunMode(String runMode) {
        this.runMode = runMode;
        return this;
    }
    public String getRunMode() {
        return this.runMode;
    }

    public StartProcessInstanceRequest setRuntimeQueue(String runtimeQueue) {
        this.runtimeQueue = runtimeQueue;
        return this;
    }
    public String getRuntimeQueue() {
        return this.runtimeQueue;
    }

    public StartProcessInstanceRequest setVersionHashCode(String versionHashCode) {
        this.versionHashCode = versionHashCode;
        return this;
    }
    public String getVersionHashCode() {
        return this.versionHashCode;
    }

    public StartProcessInstanceRequest setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
        return this;
    }
    public Integer getVersionNumber() {
        return this.versionNumber;
    }

}
