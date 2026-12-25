// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListTagMetaAssetResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListTagMetaAssetResponseBodyData> data;

    /**
     * <p>The error code. This parameter is returned when an error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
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
    public Boolean success;

    /**
     * <p>The total number of records that meet the specified conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListTagMetaAssetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTagMetaAssetResponseBody self = new ListTagMetaAssetResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTagMetaAssetResponseBody setData(java.util.List<ListTagMetaAssetResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListTagMetaAssetResponseBodyData> getData() {
        return this.data;
    }

    public ListTagMetaAssetResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListTagMetaAssetResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListTagMetaAssetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTagMetaAssetResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListTagMetaAssetResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListTagMetaAssetResponseBodyData extends TeaModel {
        /**
         * <p>The metadata entity attributes.
         * When <strong>MetaType</strong> is set to <strong>META_DATABASE</strong>, the following information is included:</p>
         * <ul>
         * <li>schemaName: the database name. For PostgreSQL databases, this is the schema name.</li>
         * <li>catalogName: the catalog name. For PostgreSQL databases, this is the database name.</li>
         * <li>dbId: the DMS database ID.</li>
         * <li>instanceResourceId: the instance resource ID. If the database is an ApsaraDB RDS instance, this value is the RDS instance ID.</li>
         * <li>dbType: the DMS database type.</li>
         * </ul>
         * <p>When <strong>MetaType</strong> is set to <strong>META_TABLE</strong>, the following information is included:</p>
         * <ul>
         * <li>schemaName: the database name. For PostgreSQL databases, this is the schema name.</li>
         * <li>catalogName: the catalog name. For PostgreSQL databases, this is the database name.</li>
         * <li>dbId: the DMS database ID.</li>
         * <li>dbType: the DMS database type.</li>
         * <li>tableName: the table name.</li>
         * <li>tableSchemaName: the table schema name. This parameter is valid only for SQL Server databases.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schemaName&quot;: &quot;test&quot;}</p>
         */
        @NameInMap("MetaEntityAttrs")
        public java.util.Map<String, ?> metaEntityAttrs;

        /**
         * <p>The metadata type. Valid values:</p>
         * <ul>
         * <li>META_DATABASE: database information.</li>
         * <li>META_TABLE: table information.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>META_DATABASE</p>
         */
        @NameInMap("MetaType")
        public String metaType;

        public static ListTagMetaAssetResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTagMetaAssetResponseBodyData self = new ListTagMetaAssetResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTagMetaAssetResponseBodyData setMetaEntityAttrs(java.util.Map<String, ?> metaEntityAttrs) {
            this.metaEntityAttrs = metaEntityAttrs;
            return this;
        }
        public java.util.Map<String, ?> getMetaEntityAttrs() {
            return this.metaEntityAttrs;
        }

        public ListTagMetaAssetResponseBodyData setMetaType(String metaType) {
            this.metaType = metaType;
            return this;
        }
        public String getMetaType() {
            return this.metaType;
        }

    }

}
