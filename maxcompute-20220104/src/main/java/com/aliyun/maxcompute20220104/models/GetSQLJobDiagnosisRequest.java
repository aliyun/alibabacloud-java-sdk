// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSQLJobDiagnosisRequest extends TeaModel {
    /**
     * <p>The ID of the SQL job instance.</p>
     * 
     * <strong>example:</strong>
     * <p>20250101000000000g0000000001</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The real-time diagnostic task ID. If omitted, both projectName and instanceId must be provided.</p>
     * 
     * <strong>example:</strong>
     * <p>5f6db3ed-0331-30a1-b657-b64621d1eb15</p>
     */
    @NameInMap("jobInsightId")
    public String jobInsightId;

    /**
     * <p>The name of the MaxCompute project to which the job instance belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>demo_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The region ID. If omitted, the region where the current request is made is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The tenant ID. If omitted, the tenant to which the current request belongs is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetSQLJobDiagnosisRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSQLJobDiagnosisRequest self = new GetSQLJobDiagnosisRequest();
        return TeaModel.build(map, self);
    }

    public GetSQLJobDiagnosisRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetSQLJobDiagnosisRequest setJobInsightId(String jobInsightId) {
        this.jobInsightId = jobInsightId;
        return this;
    }
    public String getJobInsightId() {
        return this.jobInsightId;
    }

    public GetSQLJobDiagnosisRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public GetSQLJobDiagnosisRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetSQLJobDiagnosisRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
