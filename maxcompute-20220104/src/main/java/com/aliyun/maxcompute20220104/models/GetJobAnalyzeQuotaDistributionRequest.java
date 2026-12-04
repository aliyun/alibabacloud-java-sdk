// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobAnalyzeQuotaDistributionRequest extends TeaModel {
    @NameInMap("instanceId")
    public String instanceId;

    @NameInMap("project")
    public String project;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("quotaNickname")
    public String quotaNickname;

    @NameInMap("region")
    public String region;

    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("timestamp")
    public Long timestamp;

    public static GetJobAnalyzeQuotaDistributionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobAnalyzeQuotaDistributionRequest self = new GetJobAnalyzeQuotaDistributionRequest();
        return TeaModel.build(map, self);
    }

    public GetJobAnalyzeQuotaDistributionRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetJobAnalyzeQuotaDistributionRequest setProject(String project) {
        this.project = project;
        return this;
    }
    public String getProject() {
        return this.project;
    }

    public GetJobAnalyzeQuotaDistributionRequest setQuotaNickname(String quotaNickname) {
        this.quotaNickname = quotaNickname;
        return this;
    }
    public String getQuotaNickname() {
        return this.quotaNickname;
    }

    public GetJobAnalyzeQuotaDistributionRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetJobAnalyzeQuotaDistributionRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public GetJobAnalyzeQuotaDistributionRequest setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    public Long getTimestamp() {
        return this.timestamp;
    }

}
