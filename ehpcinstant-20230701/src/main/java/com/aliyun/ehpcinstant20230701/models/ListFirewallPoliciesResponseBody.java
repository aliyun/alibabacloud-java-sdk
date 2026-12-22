// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListFirewallPoliciesResponseBody extends TeaModel {
    /**
     * <p>The firewall policy array.</p>
     */
    @NameInMap("FirewallPolicies")
    public java.util.List<ListFirewallPoliciesResponseBodyFirewallPolicies> firewallPolicies;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the query conditions. This parameter is optional and is not returned by default.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListFirewallPoliciesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFirewallPoliciesResponseBody self = new ListFirewallPoliciesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFirewallPoliciesResponseBody setFirewallPolicies(java.util.List<ListFirewallPoliciesResponseBodyFirewallPolicies> firewallPolicies) {
        this.firewallPolicies = firewallPolicies;
        return this;
    }
    public java.util.List<ListFirewallPoliciesResponseBodyFirewallPolicies> getFirewallPolicies() {
        return this.firewallPolicies;
    }

    public ListFirewallPoliciesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListFirewallPoliciesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListFirewallPoliciesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListFirewallPoliciesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListFirewallPoliciesResponseBodyFirewallPolicies extends TeaModel {
        /**
         * <p>The time when the firewall policy was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25 16:25:31</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>firewall1</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>fw-xxx</p>
         */
        @NameInMap("FirewallPolicyId")
        public String firewallPolicyId;

        /**
         * <p>The firewall policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>firewall1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The time when the firewall policy was updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25 16:25:31</p>
         */
        @NameInMap("UpdateTime")
        public String updateTime;

        public static ListFirewallPoliciesResponseBodyFirewallPolicies build(java.util.Map<String, ?> map) throws Exception {
            ListFirewallPoliciesResponseBodyFirewallPolicies self = new ListFirewallPoliciesResponseBodyFirewallPolicies();
            return TeaModel.build(map, self);
        }

        public ListFirewallPoliciesResponseBodyFirewallPolicies setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListFirewallPoliciesResponseBodyFirewallPolicies setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListFirewallPoliciesResponseBodyFirewallPolicies setFirewallPolicyId(String firewallPolicyId) {
            this.firewallPolicyId = firewallPolicyId;
            return this;
        }
        public String getFirewallPolicyId() {
            return this.firewallPolicyId;
        }

        public ListFirewallPoliciesResponseBodyFirewallPolicies setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListFirewallPoliciesResponseBodyFirewallPolicies setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListFirewallPoliciesResponseBodyFirewallPolicies setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
