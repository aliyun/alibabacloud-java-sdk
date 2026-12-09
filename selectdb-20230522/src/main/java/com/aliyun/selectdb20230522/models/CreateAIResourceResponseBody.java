// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.selectdb20230522.models;

import com.aliyun.tea.*;

public class CreateAIResourceResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public CreateAIResourceResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>06758CAB-1204-5852-A471-29C87D5C1D0F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateAIResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAIResourceResponseBody self = new CreateAIResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAIResourceResponseBody setData(CreateAIResourceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAIResourceResponseBodyData getData() {
        return this.data;
    }

    public CreateAIResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateAIResourceResponseBodyData extends TeaModel {
        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>selectdb-cn-7213cjv****</p>
         */
        @NameInMap("DBInstanceId")
        public String DBInstanceId;

        public static CreateAIResourceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAIResourceResponseBodyData self = new CreateAIResourceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAIResourceResponseBodyData setDBInstanceId(String DBInstanceId) {
            this.DBInstanceId = DBInstanceId;
            return this;
        }
        public String getDBInstanceId() {
            return this.DBInstanceId;
        }

    }

}
