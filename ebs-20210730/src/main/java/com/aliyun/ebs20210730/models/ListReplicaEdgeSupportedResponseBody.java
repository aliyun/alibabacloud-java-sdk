// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ListReplicaEdgeSupportedResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries per page for a paged query.</p>
     * <p>Valid values: 1 to 500.</p>
     * <p>Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query. An empty NextToken indicates that no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>e71d8a535bd9c****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>17EE62D8-064E-5404-8B0D-72122478****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The collection of region information.</p>
     */
    @NameInMap("SupportedRegions")
    public java.util.List<ListReplicaEdgeSupportedResponseBodySupportedRegions> supportedRegions;

    public static ListReplicaEdgeSupportedResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListReplicaEdgeSupportedResponseBody self = new ListReplicaEdgeSupportedResponseBody();
        return TeaModel.build(map, self);
    }

    public ListReplicaEdgeSupportedResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListReplicaEdgeSupportedResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListReplicaEdgeSupportedResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListReplicaEdgeSupportedResponseBody setSupportedRegions(java.util.List<ListReplicaEdgeSupportedResponseBodySupportedRegions> supportedRegions) {
        this.supportedRegions = supportedRegions;
        return this;
    }
    public java.util.List<ListReplicaEdgeSupportedResponseBodySupportedRegions> getSupportedRegions() {
        return this.supportedRegions;
    }

    public static class ListReplicaEdgeSupportedResponseBodySupportedRegionsZones extends TeaModel {
        /**
         * <p>Specifies whether replication time control (RTC) is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SupportRtc")
        public Boolean supportRtc;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static ListReplicaEdgeSupportedResponseBodySupportedRegionsZones build(java.util.Map<String, ?> map) throws Exception {
            ListReplicaEdgeSupportedResponseBodySupportedRegionsZones self = new ListReplicaEdgeSupportedResponseBodySupportedRegionsZones();
            return TeaModel.build(map, self);
        }

        public ListReplicaEdgeSupportedResponseBodySupportedRegionsZones setSupportRtc(Boolean supportRtc) {
            this.supportRtc = supportRtc;
            return this;
        }
        public Boolean getSupportRtc() {
            return this.supportRtc;
        }

        public ListReplicaEdgeSupportedResponseBodySupportedRegionsZones setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class ListReplicaEdgeSupportedResponseBodySupportedRegions extends TeaModel {
        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The collection of zone information.</p>
         */
        @NameInMap("Zones")
        public java.util.List<ListReplicaEdgeSupportedResponseBodySupportedRegionsZones> zones;

        public static ListReplicaEdgeSupportedResponseBodySupportedRegions build(java.util.Map<String, ?> map) throws Exception {
            ListReplicaEdgeSupportedResponseBodySupportedRegions self = new ListReplicaEdgeSupportedResponseBodySupportedRegions();
            return TeaModel.build(map, self);
        }

        public ListReplicaEdgeSupportedResponseBodySupportedRegions setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListReplicaEdgeSupportedResponseBodySupportedRegions setZones(java.util.List<ListReplicaEdgeSupportedResponseBodySupportedRegionsZones> zones) {
            this.zones = zones;
            return this;
        }
        public java.util.List<ListReplicaEdgeSupportedResponseBodySupportedRegionsZones> getZones() {
            return this.zones;
        }

    }

}
