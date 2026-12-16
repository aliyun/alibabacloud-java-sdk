// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class CreateLangfuseInstanceResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DBInstanceId&quot;: &quot;lfs-uf6i******&quot;}</p>
     */
    @NameInMap("Data")
    public CreateLangfuseInstanceResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>F5178C10-1407-4987-9133-DE4DC9119F75</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateLangfuseInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateLangfuseInstanceResponseBody self = new CreateLangfuseInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateLangfuseInstanceResponseBody setData(CreateLangfuseInstanceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateLangfuseInstanceResponseBodyData getData() {
        return this.data;
    }

    public CreateLangfuseInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateLangfuseInstanceResponseBodyData extends TeaModel {
        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cc-bp100p4q1g9z3****</p>
         */
        @NameInMap("DBInstanceId")
        public String DBInstanceId;

        public static CreateLangfuseInstanceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateLangfuseInstanceResponseBodyData self = new CreateLangfuseInstanceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateLangfuseInstanceResponseBodyData setDBInstanceId(String DBInstanceId) {
            this.DBInstanceId = DBInstanceId;
            return this;
        }
        public String getDBInstanceId() {
            return this.DBInstanceId;
        }

    }

}
