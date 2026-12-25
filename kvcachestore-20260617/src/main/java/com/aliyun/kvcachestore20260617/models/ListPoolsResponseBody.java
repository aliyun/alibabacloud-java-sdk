// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class ListPoolsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries returned for a single pagination request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The cursor for the next page. This parameter is empty when no more data is available. This parameter is returned for cursor-based and default pagination, but is not returned when PageNumber and PageSize are explicitly specified.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The current page number. This parameter is valid only when page number-based pagination is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. This parameter is valid only when page number-based pagination is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The total number of pages. This parameter is returned only when page number-based pagination is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageTotal")
    public Integer pageTotal;

    /**
     * <p>The list of pools.</p>
     */
    @NameInMap("Pools")
    public java.util.List<ListPoolsResponseBodyPools> pools;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id-xxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of pools. This parameter is returned only when page number-based pagination is used or no pagination parameters are specified. The value is -1 when cursor-based pagination is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListPoolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPoolsResponseBody self = new ListPoolsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPoolsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPoolsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPoolsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListPoolsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListPoolsResponseBody setPageTotal(Integer pageTotal) {
        this.pageTotal = pageTotal;
        return this;
    }
    public Integer getPageTotal() {
        return this.pageTotal;
    }

    public ListPoolsResponseBody setPools(java.util.List<ListPoolsResponseBodyPools> pools) {
        this.pools = pools;
        return this;
    }
    public java.util.List<ListPoolsResponseBodyPools> getPools() {
        return this.pools;
    }

    public ListPoolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPoolsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListPoolsResponseBodyPools extends TeaModel {
        /**
         * <p>The access endpoint, which is the user-side endpoint domain name. This parameter is returned only when the access link is active.</p>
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
         * <p>g3p-xxxxx</p>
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

        public static ListPoolsResponseBodyPools build(java.util.Map<String, ?> map) throws Exception {
            ListPoolsResponseBodyPools self = new ListPoolsResponseBodyPools();
            return TeaModel.build(map, self);
        }

        public ListPoolsResponseBodyPools setAccessEndpoint(String accessEndpoint) {
            this.accessEndpoint = accessEndpoint;
            return this;
        }
        public String getAccessEndpoint() {
            return this.accessEndpoint;
        }

        public ListPoolsResponseBodyPools setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListPoolsResponseBodyPools setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListPoolsResponseBodyPools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListPoolsResponseBodyPools setPoolId(String poolId) {
            this.poolId = poolId;
            return this;
        }
        public String getPoolId() {
            return this.poolId;
        }

        public ListPoolsResponseBodyPools setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListPoolsResponseBodyPools setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListPoolsResponseBodyPools setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
