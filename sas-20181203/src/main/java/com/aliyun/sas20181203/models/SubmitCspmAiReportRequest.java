// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SubmitCspmAiReportRequest extends TeaModel {
    /**
     * <p>The scope of check items. The value is a JSON array string. Each element contains the following fields: type (the level-1 category of the check item standard, which is the Type value returned by ListCheckStandard, such as AISPM, IDENTITY_PERMISSION, RISK, and COMPLIANCE) and standardIds (an array of level-2 category standard IDs, which are the Id values returned by ListCheckStandard). This parameter is required and must be a non-empty JSON array. Otherwise, the system returns InvalidParam.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;type&quot;:&quot;AISPM&quot;,&quot;standardIds&quot;:[1,2]},{&quot;type&quot;:&quot;COMPLIANCE&quot;,&quot;standardIds&quot;:[4,39]}]</p>
     */
    @NameInMap("CheckScope")
    public String checkScope;

    /**
     * <p>The end time of the statistical scope for the report data. The value is a UNIX timestamp in milliseconds. This parameter is required and must be later than the value of StartTime. Otherwise, the system returns InvalidParam.</p>
     * 
     * <strong>example:</strong>
     * <p>1779178400000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The reserved parameter. The server in the current version does not consume this parameter. Specifying this parameter does not take effect.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-idempotent-key</p>
     */
    @NameInMap("IdempotentKey")
    public String idempotentKey;

    /**
     * <p>The rendering language of the report. The value is stored in the filter snapshot and passed to the rendering service during the PDF rendering phase. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The report generation mode. Currently, only <strong>HISTORY_DATA</strong> (generates a report based on historical check data) is supported. If you specify other values, the system returns InvalidParam. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>HISTORY_DATA</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The name of the report. This parameter is optional. If you do not specify this parameter or leave it empty, the server automatically generates a name in the cspm_report_&lt;13-digit millisecond timestamp&gt; format.</p>
     * 
     * <strong>example:</strong>
     * <p>CSPM AI intelligent report</p>
     */
    @NameInMap("ReportName")
    public String reportName;

    /**
     * <p>The start time of the statistical scope for the report data. The value is a UNIX timestamp in milliseconds. This parameter is required and must be earlier than the value of EndTime. Otherwise, the system returns InvalidParam. This parameter is used to filter historical check data within the specified time range.</p>
     * 
     * <strong>example:</strong>
     * <p>1778573600000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The reserved parameter. The server in the current version does not consume this parameter. Specifying this parameter does not take effect.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-task-id</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The list of cloud vendors covered by the report. This parameter is required and cannot be an empty list. Otherwise, the system returns InvalidParam. Representative valid values:</p>
     * <ul>
     * <li><strong>ALIYUN</strong>: Alibaba Cloud</li>
     * <li><strong>TENCENT</strong>: Tencent Cloud</li>
     * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud</li>
     * <li><strong>MICROSOFT</strong>: Azure</li>
     * <li><strong>AWS</strong>: Amazon Web Services (AWS)
     * The backend does not perform closed enumeration validation on the values. Other vendor identifiers are subject to the actual support of the server.</li>
     * </ul>
     */
    @NameInMap("Vendors")
    public java.util.List<String> vendors;

    public static SubmitCspmAiReportRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitCspmAiReportRequest self = new SubmitCspmAiReportRequest();
        return TeaModel.build(map, self);
    }

    public SubmitCspmAiReportRequest setCheckScope(String checkScope) {
        this.checkScope = checkScope;
        return this;
    }
    public String getCheckScope() {
        return this.checkScope;
    }

    public SubmitCspmAiReportRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public SubmitCspmAiReportRequest setIdempotentKey(String idempotentKey) {
        this.idempotentKey = idempotentKey;
        return this;
    }
    public String getIdempotentKey() {
        return this.idempotentKey;
    }

    public SubmitCspmAiReportRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SubmitCspmAiReportRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public SubmitCspmAiReportRequest setReportName(String reportName) {
        this.reportName = reportName;
        return this;
    }
    public String getReportName() {
        return this.reportName;
    }

    public SubmitCspmAiReportRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public SubmitCspmAiReportRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public SubmitCspmAiReportRequest setVendors(java.util.List<String> vendors) {
        this.vendors = vendors;
        return this;
    }
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

}
