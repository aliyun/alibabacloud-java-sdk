// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SubmitCspmAiReportResponseBody extends TeaModel {
    /**
     * <p>The status code of the API call. A value of 200 indicates success. If the call fails, an error code is returned, such as InvalidParam (invalid parameter) or InternalError (internal system error).</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The information about the report task. This parameter is returned after the task is submitted and includes the report ID, initial status, and generation mode.</p>
     */
    @NameInMap("Data")
    public SubmitCspmAiReportResponseBodyData data;

    /**
     * <p>The ID of the request. Alibaba Cloud generates a unique identifier for each request to help you troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>CB03A801-7A37-5686-8DC2-0B2A5E8B0011</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. Valid values:</p>
     * <ul>
     * <li>true: The call is successful.</li>
     * <li>false: The call fails. If the call fails, the Code and Message parameters return the error code and error message.</li>
     * </ul>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SubmitCspmAiReportResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitCspmAiReportResponseBody self = new SubmitCspmAiReportResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitCspmAiReportResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public SubmitCspmAiReportResponseBody setData(SubmitCspmAiReportResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitCspmAiReportResponseBodyData getData() {
        return this.data;
    }

    public SubmitCspmAiReportResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitCspmAiReportResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SubmitCspmAiReportResponseBodyData extends TeaModel {
        /**
         * <p>The reserved field. The server in the current version does not return this field, and the value is always empty.</p>
         * 
         * <strong>example:</strong>
         * <p>1779182000000</p>
         */
        @NameInMap("CreatedTime")
        public Long createdTime;

        /**
         * <p>The report generation pattern, which serves as an echo request for the Mode parameter. Currently, only HISTORY_DATA (generates a report based on historical check data) is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>HISTORY_DATA</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The ID of the report, which is the unique identifier of the report task. The value is a 32-character hexadecimal string (a UUID without hyphens). You can use this ID to query the report by calling ListCspmAiReportHistory or export the report by calling ExportCspmAiReport.</p>
         * 
         * <strong>example:</strong>
         * <p>e25d171bf21a487b819a96d607641e36</p>
         */
        @NameInMap("ReportId")
        public String reportId;

        /**
         * <p>The status of the report task (the value displayed externally). Valid values:</p>
         * <ul>
         * <li><strong>PROCESSING</strong>: The task is being processed.</li>
         * <li><strong>SUCCESS</strong>: The report is generated.</li>
         * <li><strong>FAILED</strong>: The task failed, including timeouts.
         * When the submission API returns a response, the task is just created, and this field is always PROCESSING. To query the final status, call ListCspmAiReportHistory.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        @NameInMap("Status")
        public String status;

        public static SubmitCspmAiReportResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitCspmAiReportResponseBodyData self = new SubmitCspmAiReportResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitCspmAiReportResponseBodyData setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public SubmitCspmAiReportResponseBodyData setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public SubmitCspmAiReportResponseBodyData setReportId(String reportId) {
            this.reportId = reportId;
            return this;
        }
        public String getReportId() {
            return this.reportId;
        }

        public SubmitCspmAiReportResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
