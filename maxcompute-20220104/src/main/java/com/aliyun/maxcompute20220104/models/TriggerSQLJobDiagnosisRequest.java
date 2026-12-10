// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class TriggerSQLJobDiagnosisRequest extends TeaModel {
    /**
     * <p>The ID of the SQL job instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20250101000000000g0000000001</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The name of the MaxCompute project to which the job instance belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demo_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The region ID. If omitted, the region of the current request is used.</p>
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

    public static TriggerSQLJobDiagnosisRequest build(java.util.Map<String, ?> map) throws Exception {
        TriggerSQLJobDiagnosisRequest self = new TriggerSQLJobDiagnosisRequest();
        return TeaModel.build(map, self);
    }

    public TriggerSQLJobDiagnosisRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public TriggerSQLJobDiagnosisRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public TriggerSQLJobDiagnosisRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public TriggerSQLJobDiagnosisRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
