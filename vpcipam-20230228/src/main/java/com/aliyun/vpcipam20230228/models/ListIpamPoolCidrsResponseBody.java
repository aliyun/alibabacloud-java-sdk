// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class ListIpamPoolCidrsResponseBody extends TeaModel {
    /**
     * <p>The number of entries returned for a paginated query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Count")
    public Long count;

    /**
     * <p>The list of provisioned CIDR blocks for the IPAM pool.</p>
     */
    @NameInMap("IpamPoolCidrs")
    public java.util.List<ListIpamPoolCidrsResponseBodyIpamPoolCidrs> ipamPoolCidrs;

    /**
     * <p>The maximum number of entries to return for a paginated query. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Long maxResults;

    /**
     * <p>The token for the next query. Valid values:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, no next query is available.</li>
     * <li>If <strong>NextToken</strong> returns a value, the value is the token used to start the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9E7CCB95-62E0-534D-9B9A-71F27E8B71B1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of queried entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListIpamPoolCidrsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIpamPoolCidrsResponseBody self = new ListIpamPoolCidrsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIpamPoolCidrsResponseBody setCount(Long count) {
        this.count = count;
        return this;
    }
    public Long getCount() {
        return this.count;
    }

    public ListIpamPoolCidrsResponseBody setIpamPoolCidrs(java.util.List<ListIpamPoolCidrsResponseBodyIpamPoolCidrs> ipamPoolCidrs) {
        this.ipamPoolCidrs = ipamPoolCidrs;
        return this;
    }
    public java.util.List<ListIpamPoolCidrsResponseBodyIpamPoolCidrs> getIpamPoolCidrs() {
        return this.ipamPoolCidrs;
    }

    public ListIpamPoolCidrsResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListIpamPoolCidrsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIpamPoolCidrsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIpamPoolCidrsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListIpamPoolCidrsResponseBodyIpamPoolCidrs extends TeaModel {
        /**
         * <p>The provisioned CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.0/24</p>
         */
        @NameInMap("Cidr")
        public String cidr;

        /**
         * <p>The instance ID of the IPAM pool.</p>
         * 
         * <strong>example:</strong>
         * <p>ipam-pool-6rcq3tobayc20t****</p>
         */
        @NameInMap("IpamPoolId")
        public String ipamPoolId;

        /**
         * <p>The instance status of the provisioned CIDR block for the IPAM pool. Valid values:</p>
         * <ul>
         * <li><strong>Created</strong>: The creation is complete.</li>
         * <li><strong>Deleted</strong>: The CIDR block is deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Created</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListIpamPoolCidrsResponseBodyIpamPoolCidrs build(java.util.Map<String, ?> map) throws Exception {
            ListIpamPoolCidrsResponseBodyIpamPoolCidrs self = new ListIpamPoolCidrsResponseBodyIpamPoolCidrs();
            return TeaModel.build(map, self);
        }

        public ListIpamPoolCidrsResponseBodyIpamPoolCidrs setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public ListIpamPoolCidrsResponseBodyIpamPoolCidrs setIpamPoolId(String ipamPoolId) {
            this.ipamPoolId = ipamPoolId;
            return this;
        }
        public String getIpamPoolId() {
            return this.ipamPoolId;
        }

        public ListIpamPoolCidrsResponseBodyIpamPoolCidrs setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
