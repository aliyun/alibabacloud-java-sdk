// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatellitesResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries per page used for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. An empty string indicates that no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of environment agents. Bound tokens are not included.</p>
     */
    @NameInMap("satellites")
    public java.util.List<ListSatellitesResponseBodySatellites> satellites;

    /**
     * <p>The total number of environment agents.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListSatellitesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSatellitesResponseBody self = new ListSatellitesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSatellitesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSatellitesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSatellitesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSatellitesResponseBody setSatellites(java.util.List<ListSatellitesResponseBodySatellites> satellites) {
        this.satellites = satellites;
        return this;
    }
    public java.util.List<ListSatellitesResponseBodySatellites> getSatellites() {
        return this.satellites;
    }

    public ListSatellitesResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListSatellitesResponseBodySatellites extends TeaModel {
        /**
         * <p>The creation time in ISO 8601 format (UTC), accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The description of the environment agent. If not set, the value is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Environment agent in the production network</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The ID of the environment agent.</p>
         * 
         * <strong>example:</strong>
         * <p>sat-0123456789abcdef</p>
         */
        @NameInMap("satelliteId")
        public String satelliteId;

        /**
         * <p>The name of the environment agent.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-network</p>
         */
        @NameInMap("satelliteName")
        public String satelliteName;

        /**
         * <p>The last update time in ISO 8601 format (UTC), accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static ListSatellitesResponseBodySatellites build(java.util.Map<String, ?> map) throws Exception {
            ListSatellitesResponseBodySatellites self = new ListSatellitesResponseBodySatellites();
            return TeaModel.build(map, self);
        }

        public ListSatellitesResponseBodySatellites setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListSatellitesResponseBodySatellites setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListSatellitesResponseBodySatellites setSatelliteId(String satelliteId) {
            this.satelliteId = satelliteId;
            return this;
        }
        public String getSatelliteId() {
            return this.satelliteId;
        }

        public ListSatellitesResponseBodySatellites setSatelliteName(String satelliteName) {
            this.satelliteName = satelliteName;
            return this;
        }
        public String getSatelliteName() {
            return this.satelliteName;
        }

        public ListSatellitesResponseBodySatellites setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
