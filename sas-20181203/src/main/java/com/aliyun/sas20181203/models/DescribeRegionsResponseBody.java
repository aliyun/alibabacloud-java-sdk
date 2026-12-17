// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeRegionsResponseBody extends TeaModel {
    @NameInMap("Data")
    public java.util.List<DescribeRegionsResponseBodyData> data;

    /**
     * <strong>example:</strong>
     * <p>2C0699D3-4107-5A46-A4C4-E129A5967788</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeRegionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRegionsResponseBody self = new DescribeRegionsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRegionsResponseBody setData(java.util.List<DescribeRegionsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<DescribeRegionsResponseBodyData> getData() {
        return this.data;
    }

    public DescribeRegionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeRegionsResponseBodyData extends TeaModel {
        @NameInMap("Endpoints")
        public java.util.Map<String, DataEndpointsValue> endpoints;

        /**
         * <strong>example:</strong>
         * <p>cn-hangzhou-center</p>
         */
        @NameInMap("ManagementCenter")
        public String managementCenter;

        /**
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        public static DescribeRegionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeRegionsResponseBodyData self = new DescribeRegionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeRegionsResponseBodyData setEndpoints(java.util.Map<String, DataEndpointsValue> endpoints) {
            this.endpoints = endpoints;
            return this;
        }
        public java.util.Map<String, DataEndpointsValue> getEndpoints() {
            return this.endpoints;
        }

        public DescribeRegionsResponseBodyData setManagementCenter(String managementCenter) {
            this.managementCenter = managementCenter;
            return this;
        }
        public String getManagementCenter() {
            return this.managementCenter;
        }

        public DescribeRegionsResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
