// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetReportResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public GetReportResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetReportResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetReportResponseBody self = new GetReportResponseBody();
        return TeaModel.build(map, self);
    }

    public GetReportResponseBody setData(GetReportResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetReportResponseBodyData getData() {
        return this.data;
    }

    public GetReportResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetReportResponseBodyDataTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>对话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>f82b63b0-3703-54e8-9fde-1b967ef09b8e</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testing_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetReportResponseBodyDataTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetReportResponseBodyDataTaskRef self = new GetReportResponseBodyDataTaskRef();
            return TeaModel.build(map, self);
        }

        public GetReportResponseBodyDataTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetReportResponseBodyDataTaskRef setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetReportResponseBodyDataTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetReportResponseBodyDataTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetReportResponseBodyData extends TeaModel {
        /**
         * <p>可用性。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>available</p>
         */
        @NameInMap("Availability")
        public String availability;

        /**
         * <p>引用内容的摘要，用于核对所引用的版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>查询报告使用的业务数据，按该操作的请求结构传入。</p>
         */
        @NameInMap("Payload")
        public java.util.Map<String, ?> payload;

        /**
         * <p>发布时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("PublishedAt")
        public String publishedAt;

        /**
         * <p>用于识别不可用或失败原因的代码。</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>报告 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dd16db5f-5870-5714-ba84-04815d924c4b</p>
         */
        @NameInMap("ReportId")
        public String reportId;

        /**
         * <p>报告类型。</p>
         * 
         * <strong>example:</strong>
         * <p>execution</p>
         */
        @NameInMap("ReportType")
        public String reportType;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>结构版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SchemaVersion")
        public Long schemaVersion;

        /**
         * <p>任务引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TaskRef")
        public GetReportResponseBodyDataTaskRef taskRef;

        public static GetReportResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetReportResponseBodyData self = new GetReportResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetReportResponseBodyData setAvailability(String availability) {
            this.availability = availability;
            return this;
        }
        public String getAvailability() {
            return this.availability;
        }

        public GetReportResponseBodyData setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetReportResponseBodyData setPayload(java.util.Map<String, ?> payload) {
            this.payload = payload;
            return this;
        }
        public java.util.Map<String, ?> getPayload() {
            return this.payload;
        }

        public GetReportResponseBodyData setPublishedAt(String publishedAt) {
            this.publishedAt = publishedAt;
            return this;
        }
        public String getPublishedAt() {
            return this.publishedAt;
        }

        public GetReportResponseBodyData setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public GetReportResponseBodyData setReportId(String reportId) {
            this.reportId = reportId;
            return this;
        }
        public String getReportId() {
            return this.reportId;
        }

        public GetReportResponseBodyData setReportType(String reportType) {
            this.reportType = reportType;
            return this;
        }
        public String getReportType() {
            return this.reportType;
        }

        public GetReportResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetReportResponseBodyData setSchemaVersion(Long schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }
        public Long getSchemaVersion() {
            return this.schemaVersion;
        }

        public GetReportResponseBodyData setTaskRef(GetReportResponseBodyDataTaskRef taskRef) {
            this.taskRef = taskRef;
            return this;
        }
        public GetReportResponseBodyDataTaskRef getTaskRef() {
            return this.taskRef;
        }

    }

}
