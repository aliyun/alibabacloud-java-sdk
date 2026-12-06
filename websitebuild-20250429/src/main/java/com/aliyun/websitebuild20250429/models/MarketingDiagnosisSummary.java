// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingDiagnosisSummary extends TeaModel {
    /**
     * <p>The brand mention rate, as a percentage from 0 to 100, where 25 indicates 25%. This field is empty when the value is missing.</p>
     * 
     * <strong>example:</strong>
     * <p>0.42</p>
     */
    @NameInMap("BrandMentionRate")
    public Double brandMentionRate;

    /**
     * <p>The brand name used for analysis or diagnosis.</p>
     * 
     * <strong>example:</strong>
     * <p>Example Technology</p>
     */
    @NameInMap("BrandName")
    public String brandName;

    /**
     * <p>The diagnosis completion time, as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795658460000</p>
     */
    @NameInMap("CompletedAt")
    public Long completedAt;

    /**
     * <p>The ID of the diagnosis record.</p>
     * 
     * <strong>example:</strong>
     * <p>diagnosis_example001</p>
     */
    @NameInMap("DiagnosisId")
    public String diagnosisId;

    /**
     * <p>The web address of the diagnosis target.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/">https://example.com/</a></p>
     */
    @NameInMap("TargetUrl")
    public String targetUrl;

    /**
     * <p>The task ID used to query the processing progress.</p>
     * 
     * <strong>example:</strong>
     * <p>bwb_example001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static MarketingDiagnosisSummary build(java.util.Map<String, ?> map) throws Exception {
        MarketingDiagnosisSummary self = new MarketingDiagnosisSummary();
        return TeaModel.build(map, self);
    }

    public MarketingDiagnosisSummary setBrandMentionRate(Double brandMentionRate) {
        this.brandMentionRate = brandMentionRate;
        return this;
    }
    public Double getBrandMentionRate() {
        return this.brandMentionRate;
    }

    public MarketingDiagnosisSummary setBrandName(String brandName) {
        this.brandName = brandName;
        return this;
    }
    public String getBrandName() {
        return this.brandName;
    }

    public MarketingDiagnosisSummary setCompletedAt(Long completedAt) {
        this.completedAt = completedAt;
        return this;
    }
    public Long getCompletedAt() {
        return this.completedAt;
    }

    public MarketingDiagnosisSummary setDiagnosisId(String diagnosisId) {
        this.diagnosisId = diagnosisId;
        return this;
    }
    public String getDiagnosisId() {
        return this.diagnosisId;
    }

    public MarketingDiagnosisSummary setTargetUrl(String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }
    public String getTargetUrl() {
        return this.targetUrl;
    }

    public MarketingDiagnosisSummary setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
