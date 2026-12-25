// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableSiteMonitorResponseBody extends TeaModel {
    /**
     * <p>The result of the start operation, including the number of site monitoring tasks updated in this operation.</p>
     */
    @NameInMap("data")
    public EnableSiteMonitorResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>E429BD61-28F9-4BC7-9DCF-8E1970FEE2C4</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static EnableSiteMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableSiteMonitorResponseBody self = new EnableSiteMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableSiteMonitorResponseBody setData(EnableSiteMonitorResponseBodyData data) {
        this.data = data;
        return this;
    }
    public EnableSiteMonitorResponseBodyData getData() {
        return this.data;
    }

    public EnableSiteMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class EnableSiteMonitorResponseBodyData extends TeaModel {
        /**
         * <p>The number of site monitoring tasks updated to the running state in this start operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("count")
        public Integer count;

        public static EnableSiteMonitorResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            EnableSiteMonitorResponseBodyData self = new EnableSiteMonitorResponseBodyData();
            return TeaModel.build(map, self);
        }

        public EnableSiteMonitorResponseBodyData setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

}
