// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeCloudDriveGroupsResponseBody extends TeaModel {
    /**
     * <p>The list of team workspaces in the cloud drive.</p>
     */
    @NameInMap("CloudDriveGroups")
    public java.util.List<DescribeCloudDriveGroupsResponseBodyCloudDriveGroups> cloudDriveGroups;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Count")
    public Long count;

    /**
     * <p>The pagination token for the next query. If <code>NextToken</code> is empty, no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAV3MpHK1AP0pfERHZN5pu6nmB7qrRFJ8vmttjxPL****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>EF015AE5-B30A-5189-B519-735CEE40****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the operation is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeCloudDriveGroupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCloudDriveGroupsResponseBody self = new DescribeCloudDriveGroupsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCloudDriveGroupsResponseBody setCloudDriveGroups(java.util.List<DescribeCloudDriveGroupsResponseBodyCloudDriveGroups> cloudDriveGroups) {
        this.cloudDriveGroups = cloudDriveGroups;
        return this;
    }
    public java.util.List<DescribeCloudDriveGroupsResponseBodyCloudDriveGroups> getCloudDriveGroups() {
        return this.cloudDriveGroups;
    }

    public DescribeCloudDriveGroupsResponseBody setCount(Long count) {
        this.count = count;
        return this;
    }
    public Long getCount() {
        return this.count;
    }

    public DescribeCloudDriveGroupsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeCloudDriveGroupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeCloudDriveGroupsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos extends TeaModel {
        /**
         * <p>The email address.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:123@aliyun.com">123@aliyun.com</a></p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The username of the administrator. The username may be unreadable if it is imported from a third-party system.</p>
         * 
         * <strong>example:</strong>
         * <p>user01</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The employee ID in DingTalk.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("JobNumber")
        public String jobNumber;

        /**
         * <p>The nickname of the administrator.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("NickName")
        public String nickName;

        /**
         * <p>The phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        @NameInMap("Phone")
        public String phone;

        /**
         * <p>The nickname of the administrator.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("RealNickName")
        public String realNickName;

        /**
         * <p>The remarks.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("Remark")
        public String remark;

        public static DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos self = new DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos();
            return TeaModel.build(map, self);
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setJobNumber(String jobNumber) {
            this.jobNumber = jobNumber;
            return this;
        }
        public String getJobNumber() {
            return this.jobNumber;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public String getPhone() {
            return this.phone;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setRealNickName(String realNickName) {
            this.realNickName = realNickName;
            return this;
        }
        public String getRealNickName() {
            return this.realNickName;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

    }

    public static class DescribeCloudDriveGroupsResponseBodyCloudDriveGroups extends TeaModel {
        /**
         * <p>The list of team administrators.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;user01&quot;]</p>
         */
        @NameInMap("AdminUserIds")
        public String adminUserIds;

        /**
         * <p>The information about the administrators of the team workspace storage management.</p>
         */
        @NameInMap("AdminUserInfos")
        public java.util.List<DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos> adminUserInfos;

        /**
         * <p>The creation time. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-04-11T07:44:21Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The ID of the office network.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-959593****</p>
         */
        @NameInMap("DirectoryId")
        public String directoryId;

        /**
         * <p>The ID of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>sh1234</p>
         */
        @NameInMap("DriveId")
        public String driveId;

        /**
         * <p>The ID of the team workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cg-e70ga4ixp30ur****</p>
         */
        @NameInMap("GroupId")
        public String groupId;

        /**
         * <p>The name of the team workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>Test Team 1</p>
         */
        @NameInMap("GroupName")
        public String groupName;

        /**
         * <p>The organization ID of the team.</p>
         * 
         * <strong>example:</strong>
         * <p>org-aliyun-wy-org-id</p>
         */
        @NameInMap("OrgId")
        public String orgId;

        /**
         * <p>The size of the recycle bin in the team workspace. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024000</p>
         */
        @NameInMap("RecycleBinSize")
        public String recycleBinSize;

        /**
         * <p>The status of the team workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The total capacity of the team workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>5368709120</p>
         */
        @NameInMap("TotalSize")
        public Long totalSize;

        /**
         * <p>The size of the used space. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024000000</p>
         */
        @NameInMap("UsedSize")
        public String usedSize;

        public static DescribeCloudDriveGroupsResponseBodyCloudDriveGroups build(java.util.Map<String, ?> map) throws Exception {
            DescribeCloudDriveGroupsResponseBodyCloudDriveGroups self = new DescribeCloudDriveGroupsResponseBodyCloudDriveGroups();
            return TeaModel.build(map, self);
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setAdminUserIds(String adminUserIds) {
            this.adminUserIds = adminUserIds;
            return this;
        }
        public String getAdminUserIds() {
            return this.adminUserIds;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setAdminUserInfos(java.util.List<DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos> adminUserInfos) {
            this.adminUserInfos = adminUserInfos;
            return this;
        }
        public java.util.List<DescribeCloudDriveGroupsResponseBodyCloudDriveGroupsAdminUserInfos> getAdminUserInfos() {
            return this.adminUserInfos;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setDirectoryId(String directoryId) {
            this.directoryId = directoryId;
            return this;
        }
        public String getDirectoryId() {
            return this.directoryId;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setDriveId(String driveId) {
            this.driveId = driveId;
            return this;
        }
        public String getDriveId() {
            return this.driveId;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setOrgId(String orgId) {
            this.orgId = orgId;
            return this;
        }
        public String getOrgId() {
            return this.orgId;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setRecycleBinSize(String recycleBinSize) {
            this.recycleBinSize = recycleBinSize;
            return this;
        }
        public String getRecycleBinSize() {
            return this.recycleBinSize;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setTotalSize(Long totalSize) {
            this.totalSize = totalSize;
            return this;
        }
        public Long getTotalSize() {
            return this.totalSize;
        }

        public DescribeCloudDriveGroupsResponseBodyCloudDriveGroups setUsedSize(String usedSize) {
            this.usedSize = usedSize;
            return this;
        }
        public String getUsedSize() {
            return this.usedSize;
        }

    }

}
