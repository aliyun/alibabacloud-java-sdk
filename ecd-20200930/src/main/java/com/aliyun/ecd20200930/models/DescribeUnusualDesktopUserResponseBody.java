// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeUnusualDesktopUserResponseBody extends TeaModel {
    /**
     * <p>The token used to start the next query. If this parameter is empty, no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of query results.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The list of resources associated with unavailable AD domain accounts, including the resource ID, name, workspace information, and the names of the unavailable AD domain accounts.</p>
     */
    @NameInMap("UnusualDesktopUsers")
    public java.util.List<DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers> unusualDesktopUsers;

    public static DescribeUnusualDesktopUserResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeUnusualDesktopUserResponseBody self = new DescribeUnusualDesktopUserResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeUnusualDesktopUserResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeUnusualDesktopUserResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeUnusualDesktopUserResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public DescribeUnusualDesktopUserResponseBody setUnusualDesktopUsers(java.util.List<DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers> unusualDesktopUsers) {
        this.unusualDesktopUsers = unusualDesktopUsers;
        return this;
    }
    public java.util.List<DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers> getUnusualDesktopUsers() {
        return this.unusualDesktopUsers;
    }

    public static class DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers extends TeaModel {
        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai+dir-48*</p>
         */
        @NameInMap("OfficeSiteId")
        public String officeSiteId;

        /**
         * <p>The workspace name.</p>
         * 
         * <strong>example:</strong>
         * <p>WUYING Workspace 01</p>
         */
        @NameInMap("OfficeSiteName")
        public String officeSiteName;

        /**
         * <p>The resource ID, which is the cloud desktop ID or cloud desktop pool ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd-65zx70kkumz38p3v*</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The resource name, which is the cloud desktop name or cloud desktop pool name.</p>
         * 
         * <strong>example:</strong>
         * <p>user01&quot;s desktop</p>
         */
        @NameInMap("ResourceName")
        public String resourceName;

        /**
         * <p>The resource type. A value of desktop indicates a cloud desktop, and a value of desktopGroup indicates a cloud desktop pool.</p>
         * 
         * <strong>example:</strong>
         * <p>desktop</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The name of the unavailable AD domain account.</p>
         * 
         * <strong>example:</strong>
         * <p>user01</p>
         */
        @NameInMap("UnusualUser")
        public String unusualUser;

        public static DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers build(java.util.Map<String, ?> map) throws Exception {
            DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers self = new DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers();
            return TeaModel.build(map, self);
        }

        public DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers setOfficeSiteId(String officeSiteId) {
            this.officeSiteId = officeSiteId;
            return this;
        }
        public String getOfficeSiteId() {
            return this.officeSiteId;
        }

        public DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers setOfficeSiteName(String officeSiteName) {
            this.officeSiteName = officeSiteName;
            return this;
        }
        public String getOfficeSiteName() {
            return this.officeSiteName;
        }

        public DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers setResourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }
        public String getResourceName() {
            return this.resourceName;
        }

        public DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public DescribeUnusualDesktopUserResponseBodyUnusualDesktopUsers setUnusualUser(String unusualUser) {
            this.unusualUser = unusualUser;
            return this;
        }
        public String getUnusualUser() {
            return this.unusualUser;
        }

    }

}
