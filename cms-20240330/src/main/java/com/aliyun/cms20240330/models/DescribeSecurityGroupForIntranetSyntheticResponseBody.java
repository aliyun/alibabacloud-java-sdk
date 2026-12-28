// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeSecurityGroupForIntranetSyntheticResponseBody extends TeaModel {
    /**
     * <p>The message returned by the API operation.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The page number of the returned results. The page number for aggregated results is 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page for paginated responses. The number of security groups returned in the current response for aggregated responses.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A3B45C-D678-4012-ABC3-456D7E8901FA</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of unmanaged security groups that meet the query conditions. Each item includes the security group ID and name.</p>
     */
    @NameInMap("securityGroups")
    public java.util.List<DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups> securityGroups;

    /**
     * <p>The result status returned by the API operation. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The total number of security groups in the ECS query results for paginated responses. The total number of security groups returned in the current response for aggregated responses.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static DescribeSecurityGroupForIntranetSyntheticResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSecurityGroupForIntranetSyntheticResponseBody self = new DescribeSecurityGroupForIntranetSyntheticResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setSecurityGroups(java.util.List<DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups> securityGroups) {
        this.securityGroups = securityGroups;
        return this;
    }
    public java.util.List<DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups> getSecurityGroups() {
        return this.securityGroups;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups extends TeaModel {
        /**
         * <p>The ID of the security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp67acfmxazb4p****</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The name of the security group.</p>
         * 
         * <strong>example:</strong>
         * <p>SGTestName</p>
         */
        @NameInMap("securityGroupName")
        public String securityGroupName;

        public static DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups build(java.util.Map<String, ?> map) throws Exception {
            DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups self = new DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups();
            return TeaModel.build(map, self);
        }

        public DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public DescribeSecurityGroupForIntranetSyntheticResponseBodySecurityGroups setSecurityGroupName(String securityGroupName) {
            this.securityGroupName = securityGroupName;
            return this;
        }
        public String getSecurityGroupName() {
            return this.securityGroupName;
        }

    }

}
