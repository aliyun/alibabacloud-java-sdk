// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ExportCspmAiReportRequest extends TeaModel {
    /**
     * <p><strong>Specifies whether to forcibly re-export.</strong> Default value: <code>false</code>.</p>
     */
    @NameInMap("Force")
    public Boolean force;

    /**
     * <p><strong>The idempotency key.</strong></p>
     * 
     * <strong>example:</strong>
     * <p>export-rpt-202605190001-001</p>
     */
    @NameInMap("IdempotentKey")
    public String idempotentKey;

    /**
     * <p><strong>The CSPM AI report task ID.</strong></p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rpt_202605190001</p>
     */
    @NameInMap("ReportId")
    public String reportId;

    public static ExportCspmAiReportRequest build(java.util.Map<String, ?> map) throws Exception {
        ExportCspmAiReportRequest self = new ExportCspmAiReportRequest();
        return TeaModel.build(map, self);
    }

    public ExportCspmAiReportRequest setForce(Boolean force) {
        this.force = force;
        return this;
    }
    public Boolean getForce() {
        return this.force;
    }

    public ExportCspmAiReportRequest setIdempotentKey(String idempotentKey) {
        this.idempotentKey = idempotentKey;
        return this;
    }
    public String getIdempotentKey() {
        return this.idempotentKey;
    }

    public ExportCspmAiReportRequest setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }
    public String getReportId() {
        return this.reportId;
    }

}
