// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class ListIpamMembersResponseBody extends TeaModel {
    /**
     * <p>The number of entries returned in the paginated query.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("Count")
    public Long count;

    /**
     * <p>The maximum number of entries to return for a paginated query. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The information about the members managed by the IPAM trusted service.</p>
     */
    @NameInMap("MemberInfos")
    public java.util.List<ListIpamMembersResponseBodyMemberInfos> memberInfos;

    /**
     * <p>The token for the next query. Valid values:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, no subsequent query is available.</li>
     * <li>If <strong>NextToken</strong> returns a value, the value is the token used to start the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>B90776C8-F703-51D5-893A-AD1CA699D535</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries queried.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListIpamMembersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIpamMembersResponseBody self = new ListIpamMembersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIpamMembersResponseBody setCount(Long count) {
        this.count = count;
        return this;
    }
    public Long getCount() {
        return this.count;
    }

    public ListIpamMembersResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIpamMembersResponseBody setMemberInfos(java.util.List<ListIpamMembersResponseBodyMemberInfos> memberInfos) {
        this.memberInfos = memberInfos;
        return this;
    }
    public java.util.List<ListIpamMembersResponseBodyMemberInfos> getMemberInfos() {
        return this.memberInfos;
    }

    public ListIpamMembersResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIpamMembersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIpamMembersResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListIpamMembersResponseBodyMemberInfos extends TeaModel {
        /**
         * <p>The time when the member was added. The time is in the ISO 8601 format and the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-07-11T07:18:07Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The ID of the member.</p>
         * <ul>
         * <li><p><strong>Folder ID</strong>: the ID of the folder.</p>
         * </li>
         * <li><p><strong>Account UID</strong>: the UID of member accounts in the resource directory.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>fd-ccccncASqa</p>
         */
        @NameInMap("MemberId")
        public String memberId;

        /**
         * <p>The type of the member. Valid values:</p>
         * <ul>
         * <li><p><strong>Folder</strong>: folder.</p>
         * </li>
         * <li><p><strong>Account</strong>: member accounts in the resource directory.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Folder</p>
         */
        @NameInMap("MemberType")
        public String memberType;

        /**
         * <p>The status of the member managed by the IPAM trusted service. Valid values:</p>
         * <ul>
         * <li><strong>Created</strong>: The member is managed.</li>
         * <li><strong>Deleted</strong>: The member is removed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Created</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListIpamMembersResponseBodyMemberInfos build(java.util.Map<String, ?> map) throws Exception {
            ListIpamMembersResponseBodyMemberInfos self = new ListIpamMembersResponseBodyMemberInfos();
            return TeaModel.build(map, self);
        }

        public ListIpamMembersResponseBodyMemberInfos setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public ListIpamMembersResponseBodyMemberInfos setMemberId(String memberId) {
            this.memberId = memberId;
            return this;
        }
        public String getMemberId() {
            return this.memberId;
        }

        public ListIpamMembersResponseBodyMemberInfos setMemberType(String memberType) {
            this.memberType = memberType;
            return this;
        }
        public String getMemberType() {
            return this.memberType;
        }

        public ListIpamMembersResponseBodyMemberInfos setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
