// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateUserClawResponseBody extends TeaModel {
    @NameInMap("Data")
    public UpdateUserClawResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>32A73759-4C0F-4801-BE98-901223ACEE9A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateUserClawResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateUserClawResponseBody self = new UpdateUserClawResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateUserClawResponseBody setData(UpdateUserClawResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateUserClawResponseBodyData getData() {
        return this.data;
    }

    public UpdateUserClawResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateUserClawResponseBodyData extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
         */
        @NameInMap("ClawId")
        public String clawId;

        public static UpdateUserClawResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateUserClawResponseBodyData self = new UpdateUserClawResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateUserClawResponseBodyData setClawId(String clawId) {
            this.clawId = clawId;
            return this;
        }
        public String getClawId() {
            return this.clawId;
        }

    }

}
