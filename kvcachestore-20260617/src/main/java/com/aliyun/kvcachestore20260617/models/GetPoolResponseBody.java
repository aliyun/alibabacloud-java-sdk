// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class GetPoolResponseBody extends TeaModel {
    /**
     * <p>The pool details.</p>
     */
    @NameInMap("Pool")
    public GetPoolResponseBodyPool pool;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id-xxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetPoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPoolResponseBody self = new GetPoolResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPoolResponseBody setPool(GetPoolResponseBodyPool pool) {
        this.pool = pool;
        return this;
    }
    public GetPoolResponseBodyPool getPool() {
        return this.pool;
    }

    public GetPoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetPoolResponseBodyPool extends TeaModel {
        /**
         * <p>The access endpoint, which is the user-side endpoint domain name. This parameter is returned only when the access link is Active.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-xxxxx.epsrv-xxxxx.cn-hangzhou.privatelink.aliyuncs.com</p>
         */
        @NameInMap("AccessEndpoint")
        public String accessEndpoint;

        /**
         * <p>The creation time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-18T10:00:00Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The pool description.</p>
         * 
         * <strong>example:</strong>
         * <p>production g3 pool</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The list of account UIDs in the endpoint service whitelist.</p>
         */
        @NameInMap("EndpointServiceWhitelist")
        public java.util.List<String> endpointServiceWhitelist;

        /**
         * <p>The pool name.</p>
         * 
         * <strong>example:</strong>
         * <p>production-pool</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Pool ID</p>
         * 
         * <strong>example:</strong>
         * <p>kvcs-pool-xxx</p>
         */
        @NameInMap("PoolId")
        public String poolId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The pool status. Valid values: Creating, Created, Stopping, Stopped, Resuming, and Deleting.</p>
         * 
         * <strong>example:</strong>
         * <p>Created</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-a</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static GetPoolResponseBodyPool build(java.util.Map<String, ?> map) throws Exception {
            GetPoolResponseBodyPool self = new GetPoolResponseBodyPool();
            return TeaModel.build(map, self);
        }

        public GetPoolResponseBodyPool setAccessEndpoint(String accessEndpoint) {
            this.accessEndpoint = accessEndpoint;
            return this;
        }
        public String getAccessEndpoint() {
            return this.accessEndpoint;
        }

        public GetPoolResponseBodyPool setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetPoolResponseBodyPool setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetPoolResponseBodyPool setEndpointServiceWhitelist(java.util.List<String> endpointServiceWhitelist) {
            this.endpointServiceWhitelist = endpointServiceWhitelist;
            return this;
        }
        public java.util.List<String> getEndpointServiceWhitelist() {
            return this.endpointServiceWhitelist;
        }

        public GetPoolResponseBodyPool setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetPoolResponseBodyPool setPoolId(String poolId) {
            this.poolId = poolId;
            return this;
        }
        public String getPoolId() {
            return this.poolId;
        }

        public GetPoolResponseBodyPool setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetPoolResponseBodyPool setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetPoolResponseBodyPool setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
