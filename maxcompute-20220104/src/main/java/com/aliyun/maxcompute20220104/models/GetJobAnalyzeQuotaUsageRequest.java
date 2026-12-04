// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobAnalyzeQuotaUsageRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("project")
    public String project;

    @NameInMap("region")
    public String region;

    @NameInMap("tenantId")
    public String tenantId;

    public static GetJobAnalyzeQuotaUsageRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobAnalyzeQuotaUsageRequest self = new GetJobAnalyzeQuotaUsageRequest();
        return TeaModel.build(map, self);
    }

    public GetJobAnalyzeQuotaUsageRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetJobAnalyzeQuotaUsageRequest setProject(String project) {
        this.project = project;
        return this;
    }
    public String getProject() {
        return this.project;
    }

    public GetJobAnalyzeQuotaUsageRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetJobAnalyzeQuotaUsageRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
