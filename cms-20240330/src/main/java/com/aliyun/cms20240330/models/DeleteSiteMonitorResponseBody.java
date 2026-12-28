// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteSiteMonitorResponseBody extends TeaModel {
    /**
     * <p>The deletion result, which includes the number of site monitoring task records affected by the deletion operation.</p>
     */
    @NameInMap("data")
    public DeleteSiteMonitorResponseBodyData data;

    /**
     * <p>The ID of the request. You can use this ID to locate call logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6C4E7D2F-B1A3-4D0B-8F52-94E7A10C6B3D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteSiteMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSiteMonitorResponseBody self = new DeleteSiteMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSiteMonitorResponseBody setData(DeleteSiteMonitorResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteSiteMonitorResponseBodyData getData() {
        return this.data;
    }

    public DeleteSiteMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DeleteSiteMonitorResponseBodyData extends TeaModel {
        /**
         * <p>The number of site monitoring task records affected by the deletion operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("count")
        public Integer count;

        public static DeleteSiteMonitorResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteSiteMonitorResponseBodyData self = new DeleteSiteMonitorResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteSiteMonitorResponseBodyData setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

}
