// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class ListEdgeEvidenceResponseBody extends TeaModel {
    /**
     * <p>The lineage evidence and pagination cursor between the specified source object and target object.</p>
     */
    @NameInMap("Data")
    public ListEdgeEvidenceResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListEdgeEvidenceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEdgeEvidenceResponseBody self = new ListEdgeEvidenceResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEdgeEvidenceResponseBody setData(ListEdgeEvidenceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListEdgeEvidenceResponseBodyData getData() {
        return this.data;
    }

    public ListEdgeEvidenceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListEdgeEvidenceResponseBodyDataItems extends TeaModel {
        /**
         * <p>The inference confidence of the lineage relationship. HIGH indicates high confidence, and LOW indicates low confidence.</p>
         * 
         * <strong>example:</strong>
         * <p>HIGH</p>
         */
        @NameInMap("Confidence")
        public String confidence;

        /**
         * <p>The level of the lineage relationship. TABLE indicates the table level, and COLUMN indicates the column level.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        @NameInMap("EdgeType")
        public String edgeType;

        /**
         * <p>The time when the evidence was generated. The format is yyyy-MM-dd HH:mm:ss.SSS, accurate to milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-06 12:34:56.789</p>
         */
        @NameInMap("EventTime")
        public String eventTime;

        /**
         * <p>The process ID of the lineage evidence. You can use this ID to call GetLineageEvidence to query the original SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>202608061234567890</p>
         */
        @NameInMap("ProcessId")
        public String processId;

        /**
         * <p>The type of SQL operation that generated the lineage relationship. For example, INSERT_SELECT indicates that query results are written to the target table.</p>
         * 
         * <strong>example:</strong>
         * <p>INSERT_SELECT</p>
         */
        @NameInMap("SqlOperation")
        public String sqlOperation;

        /**
         * <p>The time when the record was last written. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1785990900000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static ListEdgeEvidenceResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListEdgeEvidenceResponseBodyDataItems self = new ListEdgeEvidenceResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListEdgeEvidenceResponseBodyDataItems setConfidence(String confidence) {
            this.confidence = confidence;
            return this;
        }
        public String getConfidence() {
            return this.confidence;
        }

        public ListEdgeEvidenceResponseBodyDataItems setEdgeType(String edgeType) {
            this.edgeType = edgeType;
            return this;
        }
        public String getEdgeType() {
            return this.edgeType;
        }

        public ListEdgeEvidenceResponseBodyDataItems setEventTime(String eventTime) {
            this.eventTime = eventTime;
            return this;
        }
        public String getEventTime() {
            return this.eventTime;
        }

        public ListEdgeEvidenceResponseBodyDataItems setProcessId(String processId) {
            this.processId = processId;
            return this;
        }
        public String getProcessId() {
            return this.processId;
        }

        public ListEdgeEvidenceResponseBodyDataItems setSqlOperation(String sqlOperation) {
            this.sqlOperation = sqlOperation;
            return this;
        }
        public String getSqlOperation() {
            return this.sqlOperation;
        }

        public ListEdgeEvidenceResponseBodyDataItems setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

    public static class ListEdgeEvidenceResponseBodyData extends TeaModel {
        /**
         * <p>The list of evidence records on the current page, sorted in descending lexicographical order of ProcessId.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListEdgeEvidenceResponseBodyDataItems> items;

        /**
         * <p>The cursor for the next page. Pass this value to AfterProcessId to continue the query. This field is empty when no more pages are available.</p>
         * 
         * <strong>example:</strong>
         * <p>202608061200000001</p>
         */
        @NameInMap("NextProcessId")
        public String nextProcessId;

        /**
         * <p>The canonical physical identifier of the source object.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.123456</p>
         */
        @NameInMap("SourceObjectName")
        public String sourceObjectName;

        /**
         * <p>The canonical physical identifier of the target object.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.654321</p>
         */
        @NameInMap("TargetObjectName")
        public String targetObjectName;

        public static ListEdgeEvidenceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListEdgeEvidenceResponseBodyData self = new ListEdgeEvidenceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListEdgeEvidenceResponseBodyData setItems(java.util.List<ListEdgeEvidenceResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListEdgeEvidenceResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListEdgeEvidenceResponseBodyData setNextProcessId(String nextProcessId) {
            this.nextProcessId = nextProcessId;
            return this;
        }
        public String getNextProcessId() {
            return this.nextProcessId;
        }

        public ListEdgeEvidenceResponseBodyData setSourceObjectName(String sourceObjectName) {
            this.sourceObjectName = sourceObjectName;
            return this;
        }
        public String getSourceObjectName() {
            return this.sourceObjectName;
        }

        public ListEdgeEvidenceResponseBodyData setTargetObjectName(String targetObjectName) {
            this.targetObjectName = targetObjectName;
            return this;
        }
        public String getTargetObjectName() {
            return this.targetObjectName;
        }

    }

}
