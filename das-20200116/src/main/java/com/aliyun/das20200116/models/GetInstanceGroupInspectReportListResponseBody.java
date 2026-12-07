// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetInstanceGroupInspectReportListResponseBody extends TeaModel {
    /**
     * <p>The returned status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>List<ReportStatus></p>
     */
    @NameInMap("Data")
    public java.util.List<GetInstanceGroupInspectReportListResponseBodyData> data;

    /**
     * <p>The message returned for the request.</p>
     * <blockquote>
     * <p>If the request is successful, <strong>Successful</strong> is returned. If the request fails, an exception message such as an error code is returned.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>B6D17591-B48B-4D31-9CD6-9B9796B2****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request was successful.</li>
     * <li><strong>false</strong>: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static GetInstanceGroupInspectReportListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetInstanceGroupInspectReportListResponseBody self = new GetInstanceGroupInspectReportListResponseBody();
        return TeaModel.build(map, self);
    }

    public GetInstanceGroupInspectReportListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetInstanceGroupInspectReportListResponseBody setData(java.util.List<GetInstanceGroupInspectReportListResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetInstanceGroupInspectReportListResponseBodyData> getData() {
        return this.data;
    }

    public GetInstanceGroupInspectReportListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetInstanceGroupInspectReportListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetInstanceGroupInspectReportListResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class GetInstanceGroupInspectReportListResponseBodyData extends TeaModel {
        /**
         * <p>The time when the task was created. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-11 00:39:00</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The end date of the report period. The format is yyyy-MM-dd. This parameter may return null for daily reports.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-30</p>
         */
        @NameInMap("EndDate")
        public String endDate;

        /**
         * <p>The diagnosis date. The format is YYYY-MM-DD.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-10</p>
         */
        @NameInMap("ReportDate")
        public String reportDate;

        /**
         * <p>The ID of the report.</p>
         * 
         * <strong>example:</strong>
         * <p>13f52040-5a6e-42c3-bb84-051f5d6d****</p>
         */
        @NameInMap("ReportId")
        public String reportId;

        /**
         * <p>The report type. Valid values: daily, weekly, and monthly. Historical data may return null, which is treated as a daily report.</p>
         * 
         * <strong>example:</strong>
         * <p>monthly</p>
         */
        @NameInMap("ReportType")
        public String reportType;

        /**
         * <p>The start date of the report period. The format is yyyy-MM-dd. This parameter may return null for daily reports.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-01</p>
         */
        @NameInMap("StartDate")
        public String startDate;

        /**
         * <p>The task status. Valid values: WAITING_UNREADY = 0, WAITING_READY = 1, PROCESSING = 2, FINISHED = 3, ERROR = 4, and STOPPED = -1.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetInstanceGroupInspectReportListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceGroupInspectReportListResponseBodyData self = new GetInstanceGroupInspectReportListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetInstanceGroupInspectReportListResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetInstanceGroupInspectReportListResponseBodyData setEndDate(String endDate) {
            this.endDate = endDate;
            return this;
        }
        public String getEndDate() {
            return this.endDate;
        }

        public GetInstanceGroupInspectReportListResponseBodyData setReportDate(String reportDate) {
            this.reportDate = reportDate;
            return this;
        }
        public String getReportDate() {
            return this.reportDate;
        }

        public GetInstanceGroupInspectReportListResponseBodyData setReportId(String reportId) {
            this.reportId = reportId;
            return this;
        }
        public String getReportId() {
            return this.reportId;
        }

        public GetInstanceGroupInspectReportListResponseBodyData setReportType(String reportType) {
            this.reportType = reportType;
            return this;
        }
        public String getReportType() {
            return this.reportType;
        }

        public GetInstanceGroupInspectReportListResponseBodyData setStartDate(String startDate) {
            this.startDate = startDate;
            return this;
        }
        public String getStartDate() {
            return this.startDate;
        }

        public GetInstanceGroupInspectReportListResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
