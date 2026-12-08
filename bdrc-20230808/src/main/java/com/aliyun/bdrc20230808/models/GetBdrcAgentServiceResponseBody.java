// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class GetBdrcAgentServiceResponseBody extends TeaModel {
    /**
     * <p>The activation information of the Agent service.</p>
     */
    @NameInMap("Data")
    public GetBdrcAgentServiceResponseBodyData data;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetBdrcAgentServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetBdrcAgentServiceResponseBody self = new GetBdrcAgentServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetBdrcAgentServiceResponseBody setData(GetBdrcAgentServiceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetBdrcAgentServiceResponseBodyData getData() {
        return this.data;
    }

    public GetBdrcAgentServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetBdrcAgentServiceResponseBodyData extends TeaModel {
        /**
         * <p>The activation time of the service. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        @NameInMap("OpenTime")
        public Long openTime;

        /**
         * <p>The activation status of the service. Valid values:</p>
         * <ul>
         * <li>NOT_OPEN: Not activated.</li>
         * <li>OPENED: Activated.</li>
         * <li>CEASED: Suspending.</li>
         * <li>CLOSED: Closed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OPENED</p>
         */
        @NameInMap("ServiceStatus")
        public String serviceStatus;

        public static GetBdrcAgentServiceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetBdrcAgentServiceResponseBodyData self = new GetBdrcAgentServiceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetBdrcAgentServiceResponseBodyData setOpenTime(Long openTime) {
            this.openTime = openTime;
            return this;
        }
        public Long getOpenTime() {
            return this.openTime;
        }

        public GetBdrcAgentServiceResponseBodyData setServiceStatus(String serviceStatus) {
            this.serviceStatus = serviceStatus;
            return this;
        }
        public String getServiceStatus() {
            return this.serviceStatus;
        }

    }

}
