// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAppDatabaseRecordResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The result of creating the site content record.</p>
     */
    @NameInMap("Data")
    public CreateAppDatabaseRecordResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>No permission to access the target site</p>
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
     * <p>Indicates whether the request was successful. For batch operations, you must also check the processing result of each record.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateAppDatabaseRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAppDatabaseRecordResponseBody self = new CreateAppDatabaseRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAppDatabaseRecordResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateAppDatabaseRecordResponseBody setData(CreateAppDatabaseRecordResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAppDatabaseRecordResponseBodyData getData() {
        return this.data;
    }

    public CreateAppDatabaseRecordResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateAppDatabaseRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAppDatabaseRecordResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAppDatabaseRecordResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether a new record was created.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Created")
        public Boolean created;

        /**
         * <p>The record returned by this operation. The fields depend on the target table.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;,&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;,&quot;revision&quot;:3}</p>
         */
        @NameInMap("Record")
        public java.util.Map<String, ?> record;

        public static CreateAppDatabaseRecordResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAppDatabaseRecordResponseBodyData self = new CreateAppDatabaseRecordResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAppDatabaseRecordResponseBodyData setCreated(Boolean created) {
            this.created = created;
            return this;
        }
        public Boolean getCreated() {
            return this.created;
        }

        public CreateAppDatabaseRecordResponseBodyData setRecord(java.util.Map<String, ?> record) {
            this.record = record;
            return this;
        }
        public java.util.Map<String, ?> getRecord() {
            return this.record;
        }

    }

}
