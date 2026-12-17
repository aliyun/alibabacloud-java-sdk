// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class UpdateAppDatabaseRecordResponseBody extends TeaModel {
    /**
     * <p>The error code returned if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The result of updating the site content record.</p>
     */
    @NameInMap("Data")
    public UpdateAppDatabaseRecordResponseBodyData data;

    /**
     * <p>The error message returned if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>You are not authorized to access the destination site</p>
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

    public static UpdateAppDatabaseRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAppDatabaseRecordResponseBody self = new UpdateAppDatabaseRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAppDatabaseRecordResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateAppDatabaseRecordResponseBody setData(UpdateAppDatabaseRecordResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateAppDatabaseRecordResponseBodyData getData() {
        return this.data;
    }

    public UpdateAppDatabaseRecordResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateAppDatabaseRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateAppDatabaseRecordResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateAppDatabaseRecordResponseBodyData extends TeaModel {
        /**
         * <p>The record returned by the operation. The fields depend on the destination table.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;,&quot;title&quot;:&quot;Recycled paper bags&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;,&quot;revision&quot;:3}</p>
         */
        @NameInMap("Record")
        public java.util.Map<String, ?> record;

        /**
         * <p>Indicates whether the record was updated by the request.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Updated")
        public Boolean updated;

        public static UpdateAppDatabaseRecordResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateAppDatabaseRecordResponseBodyData self = new UpdateAppDatabaseRecordResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateAppDatabaseRecordResponseBodyData setRecord(java.util.Map<String, ?> record) {
            this.record = record;
            return this;
        }
        public java.util.Map<String, ?> getRecord() {
            return this.record;
        }

        public UpdateAppDatabaseRecordResponseBodyData setUpdated(Boolean updated) {
            this.updated = updated;
            return this;
        }
        public Boolean getUpdated() {
            return this.updated;
        }

    }

}
