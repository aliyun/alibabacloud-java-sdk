// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListSchedulingPoliciesResponseBody extends TeaModel {
    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>04F0F334-1335-436C-A1D7-6C044FE7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of scheduling policies.</p>
     */
    @NameInMap("SchedulingPolicies")
    public java.util.List<ListSchedulingPoliciesResponseBodySchedulingPolicies> schedulingPolicies;

    /**
     * <p>The total number of entries that meet the request conditions. This parameter is optional and is not returned by default.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListSchedulingPoliciesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSchedulingPoliciesResponseBody self = new ListSchedulingPoliciesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSchedulingPoliciesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListSchedulingPoliciesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListSchedulingPoliciesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSchedulingPoliciesResponseBody setSchedulingPolicies(java.util.List<ListSchedulingPoliciesResponseBodySchedulingPolicies> schedulingPolicies) {
        this.schedulingPolicies = schedulingPolicies;
        return this;
    }
    public java.util.List<ListSchedulingPoliciesResponseBodySchedulingPolicies> getSchedulingPolicies() {
        return this.schedulingPolicies;
    }

    public ListSchedulingPoliciesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListSchedulingPoliciesResponseBodySchedulingPolicies extends TeaModel {
        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-03 18:27:16</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The name of the scheduling policy.</p>
         * 
         * <strong>example:</strong>
         * <p>policy1</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the scheduling policy.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-xxxx</p>
         */
        @NameInMap("SchedulingPolicyId")
        public String schedulingPolicyId;

        public static ListSchedulingPoliciesResponseBodySchedulingPolicies build(java.util.Map<String, ?> map) throws Exception {
            ListSchedulingPoliciesResponseBodySchedulingPolicies self = new ListSchedulingPoliciesResponseBodySchedulingPolicies();
            return TeaModel.build(map, self);
        }

        public ListSchedulingPoliciesResponseBodySchedulingPolicies setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListSchedulingPoliciesResponseBodySchedulingPolicies setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSchedulingPoliciesResponseBodySchedulingPolicies setSchedulingPolicyId(String schedulingPolicyId) {
            this.schedulingPolicyId = schedulingPolicyId;
            return this;
        }
        public String getSchedulingPolicyId() {
            return this.schedulingPolicyId;
        }

    }

}
