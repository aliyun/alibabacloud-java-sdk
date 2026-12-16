// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AggregateAppDatabaseRecordsResponseBody extends TeaModel {
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public AggregateAppDatabaseRecordsResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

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
        @NameInMap("Rows")
        public java.util.List<java.util.Map<String, ?>> rows;

        @NameInMap("Specs")
        public java.util.List<java.util.Map<String, ?>> specs;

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
