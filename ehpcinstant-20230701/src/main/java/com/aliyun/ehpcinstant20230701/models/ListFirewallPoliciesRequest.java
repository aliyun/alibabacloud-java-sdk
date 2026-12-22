// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListFirewallPoliciesRequest extends TeaModel {
    /**
     * <p>The filter conditions for the query.</p>
     */
    @NameInMap("Filter")
    public ListFirewallPoliciesRequestFilter filter;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page for a paging query. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static ListFirewallPoliciesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListFirewallPoliciesRequest self = new ListFirewallPoliciesRequest();
        return TeaModel.build(map, self);
    }

    public ListFirewallPoliciesRequest setFilter(ListFirewallPoliciesRequestFilter filter) {
        this.filter = filter;
        return this;
    }
    public ListFirewallPoliciesRequestFilter getFilter() {
        return this.filter;
    }

    public ListFirewallPoliciesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListFirewallPoliciesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public static class ListFirewallPoliciesRequestFilter extends TeaModel {
        /**
         * <p>The ID of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>fw-xxx</p>
         */
        @NameInMap("FirewallPolicyId")
        public String firewallPolicyId;

        /**
         * <p>The name of the firewall.</p>
         * 
         * <strong>example:</strong>
         * <p>firewall1</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListFirewallPoliciesRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            ListFirewallPoliciesRequestFilter self = new ListFirewallPoliciesRequestFilter();
            return TeaModel.build(map, self);
        }

        public ListFirewallPoliciesRequestFilter setFirewallPolicyId(String firewallPolicyId) {
            this.firewallPolicyId = firewallPolicyId;
            return this;
        }
        public String getFirewallPolicyId() {
            return this.firewallPolicyId;
        }

        public ListFirewallPoliciesRequestFilter setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
