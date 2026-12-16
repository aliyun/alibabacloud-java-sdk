// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AggregateAppDatabaseRecordsResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The aggregation results of the site content records.</p>
     */
    @NameInMap("Data")
    public AggregateAppDatabaseRecordsResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>You do not have permissions to access the target site</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. For batch operations, also check the processing result of each record.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static AggregateAppDatabaseRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AggregateAppDatabaseRecordsResponseBody self = new AggregateAppDatabaseRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public AggregateAppDatabaseRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AggregateAppDatabaseRecordsResponseBody setData(AggregateAppDatabaseRecordsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public AggregateAppDatabaseRecordsResponseBodyData getData() {
        return this.data;
    }

    public AggregateAppDatabaseRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AggregateAppDatabaseRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AggregateAppDatabaseRecordsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class AggregateAppDatabaseRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The grouping and aggregation results. Each row contains the grouping fields and the metrics named by the Alias parameter.</p>
         */
        @NameInMap("Rows")
        public java.util.List<java.util.Map<String, ?>> rows;

        /**
         * <p>The list of available values summarized by product specification name.</p>
         */
        @NameInMap("Specs")
        public java.util.List<java.util.Map<String, ?>> specs;

        /**
         * <p>The list of distinct values for the specified field.</p>
         */
        @NameInMap("Values")
        public java.util.List<?> values;

        public static AggregateAppDatabaseRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            AggregateAppDatabaseRecordsResponseBodyData self = new AggregateAppDatabaseRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public AggregateAppDatabaseRecordsResponseBodyData setRows(java.util.List<java.util.Map<String, ?>> rows) {
            this.rows = rows;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getRows() {
            return this.rows;
        }

        public AggregateAppDatabaseRecordsResponseBodyData setSpecs(java.util.List<java.util.Map<String, ?>> specs) {
            this.specs = specs;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getSpecs() {
            return this.specs;
        }

        public AggregateAppDatabaseRecordsResponseBodyData setValues(java.util.List<?> values) {
            this.values = values;
            return this;
        }
        public java.util.List<?> getValues() {
            return this.values;
        }

    }

}
