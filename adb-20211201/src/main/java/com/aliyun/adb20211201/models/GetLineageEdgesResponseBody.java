// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageEdgesResponseBody extends TeaModel {
    /**
     * <p>The lineage relationships of the current object and its direct upstream and downstream objects.</p>
     */
    @NameInMap("Data")
    public GetLineageEdgesResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetLineageEdgesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLineageEdgesResponseBody self = new GetLineageEdgesResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLineageEdgesResponseBody setData(GetLineageEdgesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetLineageEdgesResponseBodyData getData() {
        return this.data;
    }

    public GetLineageEdgesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetLineageEdgesResponseBodyDataDownstream extends TeaModel {
        /**
         * <p>The level of the lineage relationship. TABLE indicates the table level, and COLUMN indicates the column level.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        @NameInMap("EdgeType")
        public String edgeType;

        /**
         * <p>The estimated cumulative number of historical evidence records for the relationship. Retries or replays may cause duplicate counting. The RecentSeconds parameter does not affect this value.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("EvidenceCount")
        public Long evidenceCount;

        /**
         * <p>The time when the last lineage event occurred for the relationship. The time is in the yyyy-MM-dd HH:mm:ss.SSS format, accurate to milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-06 12:34:56.789</p>
         */
        @NameInMap("LastEventTime")
        public String lastEventTime;

        /**
         * <p>The name of the catalog to which the source object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>adb</p>
         */
        @NameInMap("SourceCatalog")
        public String sourceCatalog;

        /**
         * <p>The canonical physical identifier of the source object. This value can be used as the SourceObjectName parameter in the ListEdgeEvidence operation.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.123456</p>
         */
        @NameInMap("SourceObjectName")
        public String sourceObjectName;

        /**
         * <p>The name of the database to which the source object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("SourceSchema")
        public String sourceSchema;

        /**
         * <p>The name of the table or view corresponding to the source object.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        @NameInMap("SourceTable")
        public String sourceTable;

        /**
         * <p>The name of the catalog to which the target object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>adb</p>
         */
        @NameInMap("TargetCatalog")
        public String targetCatalog;

        /**
         * <p>The canonical physical identifier of the target object. This value can be used as the TargetObjectName parameter in the ListEdgeEvidence operation.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.654321</p>
         */
        @NameInMap("TargetObjectName")
        public String targetObjectName;

        /**
         * <p>The name of the database to which the target object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("TargetSchema")
        public String targetSchema;

        /**
         * <p>The name of the table or view corresponding to the target object.</p>
         * 
         * <strong>example:</strong>
         * <p>order_summary</p>
         */
        @NameInMap("TargetTable")
        public String targetTable;

        /**
         * <p>The time when the record was last written. The time is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1785990900000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static GetLineageEdgesResponseBodyDataDownstream build(java.util.Map<String, ?> map) throws Exception {
            GetLineageEdgesResponseBodyDataDownstream self = new GetLineageEdgesResponseBodyDataDownstream();
            return TeaModel.build(map, self);
        }

        public GetLineageEdgesResponseBodyDataDownstream setEdgeType(String edgeType) {
            this.edgeType = edgeType;
            return this;
        }
        public String getEdgeType() {
            return this.edgeType;
        }

        public GetLineageEdgesResponseBodyDataDownstream setEvidenceCount(Long evidenceCount) {
            this.evidenceCount = evidenceCount;
            return this;
        }
        public Long getEvidenceCount() {
            return this.evidenceCount;
        }

        public GetLineageEdgesResponseBodyDataDownstream setLastEventTime(String lastEventTime) {
            this.lastEventTime = lastEventTime;
            return this;
        }
        public String getLastEventTime() {
            return this.lastEventTime;
        }

        public GetLineageEdgesResponseBodyDataDownstream setSourceCatalog(String sourceCatalog) {
            this.sourceCatalog = sourceCatalog;
            return this;
        }
        public String getSourceCatalog() {
            return this.sourceCatalog;
        }

        public GetLineageEdgesResponseBodyDataDownstream setSourceObjectName(String sourceObjectName) {
            this.sourceObjectName = sourceObjectName;
            return this;
        }
        public String getSourceObjectName() {
            return this.sourceObjectName;
        }

        public GetLineageEdgesResponseBodyDataDownstream setSourceSchema(String sourceSchema) {
            this.sourceSchema = sourceSchema;
            return this;
        }
        public String getSourceSchema() {
            return this.sourceSchema;
        }

        public GetLineageEdgesResponseBodyDataDownstream setSourceTable(String sourceTable) {
            this.sourceTable = sourceTable;
            return this;
        }
        public String getSourceTable() {
            return this.sourceTable;
        }

        public GetLineageEdgesResponseBodyDataDownstream setTargetCatalog(String targetCatalog) {
            this.targetCatalog = targetCatalog;
            return this;
        }
        public String getTargetCatalog() {
            return this.targetCatalog;
        }

        public GetLineageEdgesResponseBodyDataDownstream setTargetObjectName(String targetObjectName) {
            this.targetObjectName = targetObjectName;
            return this;
        }
        public String getTargetObjectName() {
            return this.targetObjectName;
        }

        public GetLineageEdgesResponseBodyDataDownstream setTargetSchema(String targetSchema) {
            this.targetSchema = targetSchema;
            return this;
        }
        public String getTargetSchema() {
            return this.targetSchema;
        }

        public GetLineageEdgesResponseBodyDataDownstream setTargetTable(String targetTable) {
            this.targetTable = targetTable;
            return this;
        }
        public String getTargetTable() {
            return this.targetTable;
        }

        public GetLineageEdgesResponseBodyDataDownstream setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

    public static class GetLineageEdgesResponseBodyDataUpstream extends TeaModel {
        /**
         * <p>The level of the lineage relationship. TABLE indicates the table level, and COLUMN indicates the column level.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        @NameInMap("EdgeType")
        public String edgeType;

        /**
         * <p>The estimated cumulative number of historical evidence records for the relationship. Retries or replays may cause duplicate counting. The RecentSeconds parameter does not affect this value.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("EvidenceCount")
        public Long evidenceCount;

        /**
         * <p>The time when the last lineage event occurred for the relationship. The time is in the yyyy-MM-dd HH:mm:ss.SSS format, accurate to milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-06 12:34:56.789</p>
         */
        @NameInMap("LastEventTime")
        public String lastEventTime;

        /**
         * <p>The name of the catalog to which the source object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>adb</p>
         */
        @NameInMap("SourceCatalog")
        public String sourceCatalog;

        /**
         * <p>The canonical physical identifier of the source object. This value can be used as the SourceObjectName parameter in the ListEdgeEvidence operation.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.100001</p>
         */
        @NameInMap("SourceObjectName")
        public String sourceObjectName;

        /**
         * <p>The name of the database to which the source object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("SourceSchema")
        public String sourceSchema;

        /**
         * <p>The name of the table or view corresponding to the source object.</p>
         * 
         * <strong>example:</strong>
         * <p>order_events</p>
         */
        @NameInMap("SourceTable")
        public String sourceTable;

        /**
         * <p>The name of the catalog to which the target object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>adb</p>
         */
        @NameInMap("TargetCatalog")
        public String targetCatalog;

        /**
         * <p>The canonical physical identifier of the target object. This value can be used as the TargetObjectName parameter in the ListEdgeEvidence operation.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.123456</p>
         */
        @NameInMap("TargetObjectName")
        public String targetObjectName;

        /**
         * <p>The name of the database to which the target object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("TargetSchema")
        public String targetSchema;

        /**
         * <p>The name of the table or view corresponding to the target object.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        @NameInMap("TargetTable")
        public String targetTable;

        /**
         * <p>The time when the record was last written. The time is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1785990900000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static GetLineageEdgesResponseBodyDataUpstream build(java.util.Map<String, ?> map) throws Exception {
            GetLineageEdgesResponseBodyDataUpstream self = new GetLineageEdgesResponseBodyDataUpstream();
            return TeaModel.build(map, self);
        }

        public GetLineageEdgesResponseBodyDataUpstream setEdgeType(String edgeType) {
            this.edgeType = edgeType;
            return this;
        }
        public String getEdgeType() {
            return this.edgeType;
        }

        public GetLineageEdgesResponseBodyDataUpstream setEvidenceCount(Long evidenceCount) {
            this.evidenceCount = evidenceCount;
            return this;
        }
        public Long getEvidenceCount() {
            return this.evidenceCount;
        }

        public GetLineageEdgesResponseBodyDataUpstream setLastEventTime(String lastEventTime) {
            this.lastEventTime = lastEventTime;
            return this;
        }
        public String getLastEventTime() {
            return this.lastEventTime;
        }

        public GetLineageEdgesResponseBodyDataUpstream setSourceCatalog(String sourceCatalog) {
            this.sourceCatalog = sourceCatalog;
            return this;
        }
        public String getSourceCatalog() {
            return this.sourceCatalog;
        }

        public GetLineageEdgesResponseBodyDataUpstream setSourceObjectName(String sourceObjectName) {
            this.sourceObjectName = sourceObjectName;
            return this;
        }
        public String getSourceObjectName() {
            return this.sourceObjectName;
        }

        public GetLineageEdgesResponseBodyDataUpstream setSourceSchema(String sourceSchema) {
            this.sourceSchema = sourceSchema;
            return this;
        }
        public String getSourceSchema() {
            return this.sourceSchema;
        }

        public GetLineageEdgesResponseBodyDataUpstream setSourceTable(String sourceTable) {
            this.sourceTable = sourceTable;
            return this;
        }
        public String getSourceTable() {
            return this.sourceTable;
        }

        public GetLineageEdgesResponseBodyDataUpstream setTargetCatalog(String targetCatalog) {
            this.targetCatalog = targetCatalog;
            return this;
        }
        public String getTargetCatalog() {
            return this.targetCatalog;
        }

        public GetLineageEdgesResponseBodyDataUpstream setTargetObjectName(String targetObjectName) {
            this.targetObjectName = targetObjectName;
            return this;
        }
        public String getTargetObjectName() {
            return this.targetObjectName;
        }

        public GetLineageEdgesResponseBodyDataUpstream setTargetSchema(String targetSchema) {
            this.targetSchema = targetSchema;
            return this;
        }
        public String getTargetSchema() {
            return this.targetSchema;
        }

        public GetLineageEdgesResponseBodyDataUpstream setTargetTable(String targetTable) {
            this.targetTable = targetTable;
            return this;
        }
        public String getTargetTable() {
            return this.targetTable;
        }

        public GetLineageEdgesResponseBodyDataUpstream setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

    public static class GetLineageEdgesResponseBodyData extends TeaModel {
        /**
         * <p>The list of direct downstream relationships. The source object of each relationship is the object queried in this request.</p>
         */
        @NameInMap("Downstream")
        public java.util.List<GetLineageEdgesResponseBodyDataDownstream> downstream;

        /**
         * <p>The canonical physical identifier of the lineage object queried in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.123456</p>
         */
        @NameInMap("ObjectName")
        public String objectName;

        /**
         * <p>The object type. TABLE indicates a table, TABLE_COLUMN indicates a column in a table, VIEW indicates a view, and VIEW_COLUMN indicates a column in a view.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>The list of direct upstream relationships. The target object of each relationship is the object queried in this request.</p>
         */
        @NameInMap("Upstream")
        public java.util.List<GetLineageEdgesResponseBodyDataUpstream> upstream;

        public static GetLineageEdgesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetLineageEdgesResponseBodyData self = new GetLineageEdgesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetLineageEdgesResponseBodyData setDownstream(java.util.List<GetLineageEdgesResponseBodyDataDownstream> downstream) {
            this.downstream = downstream;
            return this;
        }
        public java.util.List<GetLineageEdgesResponseBodyDataDownstream> getDownstream() {
            return this.downstream;
        }

        public GetLineageEdgesResponseBodyData setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public GetLineageEdgesResponseBodyData setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetLineageEdgesResponseBodyData setUpstream(java.util.List<GetLineageEdgesResponseBodyDataUpstream> upstream) {
            this.upstream = upstream;
            return this;
        }
        public java.util.List<GetLineageEdgesResponseBodyDataUpstream> getUpstream() {
            return this.upstream;
        }

    }

}
