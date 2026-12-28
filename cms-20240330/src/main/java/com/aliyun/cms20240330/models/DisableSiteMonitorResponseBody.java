// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableSiteMonitorResponseBody extends TeaModel {
    /**
     * <p>The result of disabling the site monitoring task, including the number of task records updated by this operation.</p>
     */
    @NameInMap("data")
    public DisableSiteMonitorResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3B817A2E-6D54-4AC8-9D7B-2ACF5E71480C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DisableSiteMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableSiteMonitorResponseBody self = new DisableSiteMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableSiteMonitorResponseBody setData(DisableSiteMonitorResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DisableSiteMonitorResponseBodyData getData() {
        return this.data;
    }

    public DisableSiteMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DisableSiteMonitorResponseBodyData extends TeaModel {
        /**
         * <p>The number of site monitoring task records updated by this disable operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("count")
        public Integer count;

        public static DisableSiteMonitorResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DisableSiteMonitorResponseBodyData self = new DisableSiteMonitorResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DisableSiteMonitorResponseBodyData setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

}
