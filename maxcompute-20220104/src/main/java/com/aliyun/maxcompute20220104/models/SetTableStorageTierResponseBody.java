// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SetTableStorageTierResponseBody extends TeaModel {
    /**
     * <p>The list of tables or partitions for which the storage tier configuration failed. An empty list is returned if all operations succeed.</p>
     */
    @NameInMap("data")
    public java.util.List<SetTableStorageTierResponseBodyData> data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SetTableStorageTierResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetTableStorageTierResponseBody self = new SetTableStorageTierResponseBody();
        return TeaModel.build(map, self);
    }

    public SetTableStorageTierResponseBody setData(java.util.List<SetTableStorageTierResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<SetTableStorageTierResponseBodyData> getData() {
        return this.data;
    }

    public SetTableStorageTierResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public SetTableStorageTierResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public SetTableStorageTierResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public SetTableStorageTierResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SetTableStorageTierResponseBodyData extends TeaModel {
        /**
         * <p>The cause of the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified partition does not exist.</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The partition expression.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20261123/region=cn</p>
         */
        @NameInMap("partitionSpec")
        public String partitionSpec;

        /**
         * <p>The name of the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("schemaName")
        public String schemaName;

        /**
         * <p>The target storage tier.</p>
         * 
         * <strong>example:</strong>
         * <p>lowfrequency</p>
         */
        @NameInMap("storageTier")
        public String storageTier;

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        @NameInMap("tableName")
        public String tableName;

        public static SetTableStorageTierResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SetTableStorageTierResponseBodyData self = new SetTableStorageTierResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SetTableStorageTierResponseBodyData setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public SetTableStorageTierResponseBodyData setPartitionSpec(String partitionSpec) {
            this.partitionSpec = partitionSpec;
            return this;
        }
        public String getPartitionSpec() {
            return this.partitionSpec;
        }

        public SetTableStorageTierResponseBodyData setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public SetTableStorageTierResponseBodyData setStorageTier(String storageTier) {
            this.storageTier = storageTier;
            return this;
        }
        public String getStorageTier() {
            return this.storageTier;
        }

        public SetTableStorageTierResponseBodyData setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

}
