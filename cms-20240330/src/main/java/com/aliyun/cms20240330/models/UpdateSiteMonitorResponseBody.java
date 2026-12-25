// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateSiteMonitorResponseBody extends TeaModel {
    /**
     * <p>The update result of the site monitoring task.</p>
     */
    @NameInMap("data")
    public UpdateSiteMonitorResponseBodyData data;

    /**
     * <p>The ID of this update request, which can be used to locate request logs.</p>
     * 
     * <strong>example:</strong>
     * <p>2E24A6C0-1038-49B6-97D2-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateSiteMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSiteMonitorResponseBody self = new UpdateSiteMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSiteMonitorResponseBody setData(UpdateSiteMonitorResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateSiteMonitorResponseBodyData getData() {
        return this.data;
    }

    public UpdateSiteMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateSiteMonitorResponseBodyData extends TeaModel {
        /**
         * <p>The number of site monitoring tasks successfully updated by this request.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("count")
        public Integer count;

        public static UpdateSiteMonitorResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateSiteMonitorResponseBodyData self = new UpdateSiteMonitorResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateSiteMonitorResponseBodyData setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

}
