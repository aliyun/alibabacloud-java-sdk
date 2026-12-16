// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteUserClawResponseBody extends TeaModel {
    @NameInMap("Data")
    public DeleteUserClawResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>32A73759-4C0F-4801-BE98-901223ACEE9A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteUserClawResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteUserClawResponseBody self = new DeleteUserClawResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteUserClawResponseBody setData(DeleteUserClawResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteUserClawResponseBodyData getData() {
        return this.data;
    }

    public DeleteUserClawResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DeleteUserClawResponseBodyData extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
         */
        @NameInMap("ClawId")
        public String clawId;

        public static DeleteUserClawResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteUserClawResponseBodyData self = new DeleteUserClawResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteUserClawResponseBodyData setClawId(String clawId) {
            this.clawId = clawId;
            return this;
        }
        public String getClawId() {
            return this.clawId;
        }

    }

}
